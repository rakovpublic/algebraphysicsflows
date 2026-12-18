# End-to-end typed flow outputs (T5801–T5812)

**Session 86 (T5681–T5850), structural mode, gate v21 (2026-12-18):** **SST-86 = `SM_STRUCT_CONDITIONAL[P*]`**; [SEL] `NO_GO_SCOPED[I86^{≤3}]`; [FAM] `NO_GO_SCOPED[I86^{≤3} × AD-62]`; X_GAUGE `NO_GO_SCOPED[U86-BLD × FL86]`; SEL_B filtration only; X_TENSOR `NO_GO_SCOPED`, Lorentz BLOCKED; SM NOT_DERIVED natively; 0/54 N-gates; HC unchanged; AD-64 NOT YET.

Flow `sm-flow-86`: I86 + P* (typed premise nodes) → eight outputs, hashed and committed in S86-RESULTS a75dbfb5 **before** `sm-comparator-86` ran.

| output | sha256 (frozen) | comparator |
|---|---|---|
| gpp_structure_constants | d4d0513eed40b368… | MATCH |
| hypercharge_generator_and_spectrum_on_W | 266659d6598af5b3… | MATCH |
| chirality_assignment | 52eabb8c204e33bf… | MATCH |
| sector_content_and_multiplicities | efdd5bcb807d347f… | MATCH |
| family_structure | 6797f746c362f741… | NOT_DERIVED_IN_FLOW |
| yukawa_selection_pattern | 7641cce445713687… | MATCH |
| doublet_triplet_sector | 4eb6f5a51925f6d4… | MATCH |
| anomaly_sums | 91146e23bc432d1f… | MATCH |

Yukawa: 4 SM pairs found among the structural couplings, 13 extra structural couplings; target table sha48 238271538275213. Family multiplicity is not derived (NOT_DERIVED_IN_FLOW). All outputs are CONDITIONAL_ON_PRINCIPLE[P*]; this is not a native SM derivation.

## Task verdicts

| task | ★ | title | verdict | evidence |
|---|---|---|---|---|
| 5801 | ★ | End-to-end typed flow from I86 plus P* | `CONDITIONAL` | sm-flow-86 row 5801 + output rows: the flow runs from I86 plus P* (typed premise nodes) with no target data; 8 outputs computed; every output is CONDITIONAL_ON_PRINCIPLE[P*]. |
| 5802 | ★ | Output hashing and separate SM comparator | `PROVEN_AND_IMPLEMENTED` | FLOW_HASHES_S86.json committed in S86-RESULTS a75dbfb5 before sm-comparator-86 ran; COMPARATOR_S86.json: 8/8 frozen hashes verified; outputs 0,1,2,3,5,6,7 MATCH, output 4 (family) NOT_DERIVED_IN_FLOW; Python I8 checks order and isolation. |
| 5803 | ★ | SST-86 terminal theorem | `CONDITIONAL` | sst86-certificate-86 row 5803: SM_STRUCT_CONDITIONAL[P*] (code 1); 20 minimal P*, min 6; struct86-matrix column I86+P* gate CONDITIONAL; native column BLOCKED. |
| 5804 | ★ | SST-86 certificate pack | `PROVEN_COMPUTER_ASSISTED` | SST-86 certificate pack: closure, residue matrix, PMT bitmap, minimal sets, leave-one-out table, consistency rows, flow hashes, comparator, Lean finite certificates, Python I1-I9. |
| 5805 | ★ | Gate v21 and STRUCT86 | `PROVEN_AND_IMPLEMENTED` | gate-v21: 1804 nodes, 4232 edges, 101 EXT, 0 violations, 86 S86 nodes, 44 STRUCT86, 0 pre-86 nodes changed; Python I9 re-validates the JSON. |
| 5806 |  | Flow output: g'' structure constants | `CONDITIONAL` | sm-flow-86 rows 5806/15806/25806/35806: g'' dim 12 = derived 11 + centre 1, minimal ideals of dims 8 and 3; 220 Jacobi triples, 0 violations (Python I8, Lean Jacobi86.lean Lean 4.15.0: 3/3 files FINITE_CERTIFICATE_CHECKED (native_decide), 0 PROVEN_FORMALLY_CHECKED). CONDITIONAL_ON_PRINCIPLE[P*]. |
| 5807 |  | Flow output: hypercharge generator and spectrum | `CONDITIONAL` | sm-flow-86 rows 5807/15807: centre generator spectrum on W, primitive integer normalisation (CONVENTION) relative to the largest sector. CONDITIONAL_ON_PRINCIPLE[P*]. |
| 5808 |  | Flow output: chirality assignment | `CONDITIONAL` | sm-flow-86 rows 5808/15808: W vs W*: 16 dims, 1 self-conjugate pair, 15 unpaired dims (chiral). CONDITIONAL_ON_PRINCIPLE[P*]. |
| 5809 |  | Flow output: sector content/multiplicities | `CONDITIONAL` | sm-flow-86 rows 5809/15809: 6 irreducible inequivalent sectors (computed); multiplicities: family structure End_g''(W) = 6 with [FAM] NO_GO_SCOPED, so no family multiplicity is derived (comparator: NOT_DERIVED_IN_FLOW). |
| 5810 |  | Flow output: Yukawa selection rules | `CONDITIONAL` | sm-flow-86 Yukawa rows (tag 5811): 21 pairs, 17 allowed structural couplings; coupling values not derived. (Row tags 5810-5813 are shifted by one against the ledger titles because the family output occupies tag 5810.) |
| 5811 |  | Flow output: doublet/triplet sector | `CONDITIONAL` | sm-flow-86 doublet/triplet rows (tag 5812): irreducible dimensions per minimal ideal computed: (1,2), (3,1), (3,1), (3,2), (1,1), (1,1). |
| 5812 |  | Flow output: anomaly sums | `PROVEN_AND_IMPLEMENTED` | sm-flow-86 anomaly rows (tag 5813): all anomaly sums 0 from the derived spectrum; consistency only, not a selector (Python I8). |
