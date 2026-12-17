# D-STRAT completion through θ-groups (Session 82, T5016–T5040)

Native maps: `CCDRFinitePath.root-grading-82` (Cartan-matrix root systems, single-node gradings), `theta-identify-82` (Ψ: gl5 → End Λ²C⁵, slice map), `dstrat-orbits-82` (exact normal forms, mod-p fingerprint screens, duality, Kronecker types, closure limits).
Literature counts (Gauger 1973; Galitski–Timashev 1999: 2, 5, 17, 38; 106 nilpotent orbits at k = 5) are labels only (AD-36); completeness at k = 3, 4 enters as the GENERIC premise X.CITED_GR_CLASS.

## θ-group maps

| k | θ-group | node | d0 (gl5 ⊕ sl_k) | g1 = 10k | graded dims | classifies P7 action? |
|---|---|---|---|---|---|---|
| 1 | D5 | 4 | 25 | 10 | 25, 10 | yes: Gr(k) orbits = GL5×GLk orbits of rank-k tensors (map Ψ exact; module iso via cited irreducibility) |
| 2 | E6 | 2 | 28 | 20 | 28, 20, 5 | yes: Gr(k) orbits = GL5×GLk orbits of rank-k tensors (map Ψ exact; module iso via cited irreducibility) |
| 3 | E7 | 4 | 33 | 30 | 33, 30, 15, 5 | yes: Gr(k) orbits = GL5×GLk orbits of rank-k tensors (map Ψ exact; module iso via cited irreducibility) |
| 4 | E8 | 4 | 40 | 40 | 40, 40, 30, 20, 10, 4 | yes: Gr(k) orbits = GL5×GLk orbits of rank-k tensors (map Ψ exact; module iso via cited irreducibility) |
| 5 | E8-Z/5 | Z/5 of node 4 | 48 | 50 | 48, 50, 50, 50, 50 | yes for the generic stratum; little Weyl group G16 (order 600, 48 reflections, degrees 20, 30) — label |

Erratum: the prompt's E8 list omits one 40; the computed grading is 40, 40, 30, 20, 10, 4.

## D-STRAT by k

| k | orbits | status | certificate | θ-group | note |
|---|---|---|---|---|---|
| 0 | 1 | PROVEN_AND_IMPLEMENTED | point | - | - |
| 1 | 2 | PROVEN_COMPUTER_ASSISTED | exact NF + pool screen 55 -> 2 | D5 θ-group | rank 2 / rank 4 |
| 2 | 5 | PROVEN_COMPUTER_ASSISTED | Kronecker types 5/5; screen 1485 -> 5; closure 7/10 | E6 θ-group | complete |
| 3 | 17 | CONDITIONAL [X.CITED_GR_CLASS] | lower bound 17 certified; screen 26190 -> 17; closure 53/131 | E7 θ-group | cited completeness |
| 4 | 38 | CONDITIONAL [X.CITED_GR_CLASS] | lower bound 38 certified; screen 337365 -> 38; closure 173/668 | E8 θ-group | cited completeness |
| 5 | ∞ (1 modulus) | BLOCKED_WITH_EXACT_REASON | generic: scalar stabiliser, orbit dim 24, Hilbert h(2..4) = 10, 15, 20 | E8-Z/5 θ-group, W = G16 | 106 nilpotent orbits + mixed strata not enumerated |
| 6 | 38 | CONDITIONAL [X.CITED_GR_CLASS] | duality with k = 4 (38/38) | dual E8 | via k = 4 |
| 7 | 17 | CONDITIONAL [X.CITED_GR_CLASS] | duality with k = 3 (17/17) | dual E7 | via k = 3 |
| 8 | 5 | PROVEN_COMPUTER_ASSISTED | duality with k = 2 | dual E6 | complete |
| 9 | 2 | PROVEN_COMPUTER_ASSISTED | duality with k = 1 | dual D5 | complete |
| 10 | 1 | PROVEN_AND_IMPLEMENTED | point | - | - |

## Kronecker types (k = 2)

| Kronecker type (k = 2) | stabiliser dim |
|---|---|
| L1+J1 | 14 |
| L0+2J1 | 12 |
| L0+J2 | 11 |
| L1+2L0 | 8 |
| L2 | 16 |

## Exact blocker

k = 5: the special strata (nilpotent cone of the E8-Z/5 θ-group, 106 orbits by the cited count, plus mixed semisimple–nilpotent strata over the 1-parameter Cartan family) are not enumerated natively. T5028, T5032, T5040, T5142, T5151 are BLOCKED_WITH_EXACT_REASON.
