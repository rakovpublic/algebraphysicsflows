# Fermionic realisation S100 (five-way record)

Session 100 (T8061-T8230), structural / algebraic only: no physical identification, no premise adoption (AD-97 NOT YET, AD-85 pending), q_source = 1 HARD_CORE, STRICT governs, SPLIT_ALL separate, CI_NOT_RUN.

`FERMIONIC_REALIZATION_NOT_DERIVED[gauge rep CONDITIONAL; carrier BOSONIC_DIMENSION_MATCH_ONLY; Lorentz BLOCKED (product lemma exact, conditional); chirality NOT_DERIVED; J/gamma/D NOT_APPLICABLE]`

| component | status | evidence |
|---|---|---|
| gauge_representation | CONDITIONAL | S93 terminal H_F = W + W-bar, dim 32 (conditional on the S93 premises); a gauge representation does not certify fermions |
| fermionic_state_carrier | BOSONIC_DIMENSION_MATCH_ONLY | complex dimension 32 = 2 x 16 matches one generation; no Grassmann / spin-statistics structure on the carrier |
| lorentz_compatibility | LORENTZ_BLOCKED | no native Lorentz / spin^c datum (Session85Gauge, AD-49); conditional product lemma S (x) H_F: Cl(3,1) relations true, commutes with internal true |
| chirality | NOT_DERIVED | no native grading gamma; volume element squares to -1 over R; orbifold chirality steps source-asserted (Q100-3.7.3) |
| real_structure_grading_dirac | NOT_APPLICABLE | no finite spectral triple constructed (A3_FINITE_MAP_NOT_DERIVED) |

- product lemma: {"clifford_relations": true, "signature": "(3,1) real, 4x4", "commutes_with_internal": true, "internal_dim": 2, "volume_element_square": "-1", "chirality_over_R": "NOT_DIAGONALISABLE_OVER_R (needs a complex structure)"}
- Lorentz: `LORENTZ_BLOCKED[no native Lorentz datum; exact real Cl(3,1) product lemma holds conditionally on an external spinor factor]`
- gauge representation certifies fermions: False; dimension match certifies carrier: False; chirality claimed native: False.
- independent check: real Cl(3,1) generators rebuilt (s1 x I, s3 x I, e x e, e x s1), anticommutators 2 eta and volume element square -1 verified.
