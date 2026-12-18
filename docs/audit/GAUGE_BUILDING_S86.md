# Gauge and fields — Tits building (Block D, T5746–T5770)

**Session 86 (T5681–T5850), structural mode, gate v21 (2026-12-18):** **SST-86 = `SM_STRUCT_CONDITIONAL[P*]`**; [SEL] `NO_GO_SCOPED[I86^{≤3}]`; [FAM] `NO_GO_SCOPED[I86^{≤3} × AD-62]`; X_GAUGE `NO_GO_SCOPED[U86-BLD × FL86]`; SEL_B filtration only; X_TENSOR `NO_GO_SCOPED`, Lorentz BLOCKED; SM NOT_DERIVED natively; 0/54 N-gates; HC unchanged; AD-64 NOT YET.

Rule 32 stages (AD-61: building transport native only if choice-free; projection ≠ connection):

| stage | result | row |
|---|---|---|
| building geometry | native: 16 complexes, 129 edges, stabiliser 35, edge algebra 28 | building-86 5746/15746 |
| combinatorial projection | native on every ordered adjacent pair; induces no fibre isomorphism | tits-projection-86 5754 |
| fibre lift (TAUT, DUAL, L2, SPLINE) | Hom_h = 0 on tested edges: S1 fails | fibre-lift-86 5749 |
| fibre lift (SPLUS) | identity, passes S1–S3 (constant fibre) | fibre-lift-86 5749 |
| connection / holonomy | only the flat identity transport; holonomy trivial | holonomy-building-86 5758 |
| curvature | 0 on 94 triangles | curvature-86 5759 |
| X_GAUGE | NO_GO_SCOPED[U86-BLD × FL86] | gauge-terminal-86 5762 |
| SEL_B | filtration N ⊂ L only (0/129 invariant complements) | selb-building-86 5751 |
| X_TENSOR | NO_GO_SCOPED[U86-BLD × FL86]; Lorentz factor BLOCKED (AD-49) | tensor-terminal-86 5764 |

The word *gauge connection* is not used for any construction here.

## Task verdicts

| task | ★ | title | verdict | evidence |
|---|---|---|---|---|
| 5746 | ★ | Building of label parabolics | `PROVEN_AND_IMPLEMENTED` | building-86 rows 5746/15746: 16 complexes, 129 edges; vertex stabiliser dim 35, edge algebra dim 28 on every edge; so(10) realised by 45 independent Z_ab; Weyl distance 1 on every edge. |
| 5747 | ★ | Tits projection and fibre-lift separation | `NO_GO_SCOPED[U86-BLD x FL86]` | tits-projection-86 rows 5754: the combinatorial projection L_x -> L_x cap L_y is defined on every ordered adjacent pair (native), last column 0: it induces no linear fibre isomorphism; fibre-lift-86 rows 5749: TAUT, DUAL, L2, SPLINE have no h-equivariant edge map (Hom_h = 0), only the constant SPLUS fibre passes S1-S3. |
| 5748 | ★ | Loop composites and holonomy | `NO_GO_SCOPED[U86-BLD x FL86]` | holonomy-building-86 rows 5758: combinatorial projections close on some triangles and not on others (columns 6/7); the only composable canonical transport (SPLUS identity) has trivial holonomy on every triangle (column 4 = 0). |
| 5749 | ★ | Discrete curvature | `PROVEN_COMPUTER_ASSISTED` | curvature-86 row 5759: 1 fibre with a canonical transport (SPLUS), curvature zero on all 94 triangles; 0 fibres with non-zero curvature. A flat identity transport, not a gauge connection. |
| 5750 | ★ | X_GAUGE terminal | `NO_GO_SCOPED[U86-BLD x FL86]` | gauge-terminal-86 row 5762: code 2 NO_GO_SCOPED[U86-BLD x FL86]: building geometry native; projection native; fibre lift only for the constant fibre; no non-trivial invertible connection; holonomy trivial; no comparison with g'' possible. |
| 5751 | ★ | SEL_B / N_e via building residues | `NO_GO_SCOPED[U86-BLD]` | selb-building-86 rows 5751/15751: on all 129 edges N = L_x cap L_y (dim 3) has no h_xy-invariant complement in L_x (quotient dim 2): filtration only, SEL_B code 1; no native N_e field. |
| 5752 | ★ | X_TENSOR / X_TENSOR_SECT terminal | `NO_GO_SCOPED[U86-BLD x FL86]` | tensor-terminal-86 row 5764: 0 Hom_h dimensions equal to 3 among the tested pairs; X_TENSOR code 2 NO_GO_SCOPED[U86-BLD x FL86]; Lorentz factor not native (BLOCKED under AD-49). |
| 5753 |  | TR85 regression | `PROVEN_AND_IMPLEMENTED` | TR85 regression: S85 holonomy-cx85 rows reproduced by Session85CriticalDerivationTest (127 tests, 0 failures, 0 errors (Session70-86 CriticalDerivationTest x17 + ConcreteAlgebrasTest#runtimeRegistrationsMatchTheCoverageManifest; 10:28 min; S85 baseline 119/0 reproduced + 8 S86)); its no-go stays scoped to U85-CX x TR85. |
| 5754 |  | Gauge covariance tests | `PROVEN_COMPUTER_ASSISTED` | tits-projection-86 rows 5754 and fibre-lift-86: projection equivariant and defined on inverse edges; fibre lifts fail S1 (no equivariant map) for 4 of 5 fibres. |
| 5755 |  | Building transport and NPU | `PROVEN_COMPUTER_ASSISTED` | npu-building-86 rows 5700: NPU constrains residues (all neighbours in one isotropic 3-space) but does not produce a fibre transport (fibre-lift-86 unchanged on NPU complexes). |
| 5756 |  | Yukawa with building transport | `NO_GO_SCOPED[U86-BLD x FL86]` | No transported Yukawa coupling: only algebraic selection (sm-flow-86 yukawa rows: 21 pairs, 17 allowed structural couplings, values not derived); building transport is the SPLUS identity only. |
| 5757 |  | Doublet–triplet via panels | `NO_GO_SCOPED[U86-BLD]` | selb-building-86: panel residues give the filtration N in L only; no invariant doublet/triplet splitting on any edge. |
| 5758 |  | Anomaly sums on flow outputs | `PROVEN_AND_IMPLEMENTED` | Anomaly sums from the typed flow outputs (sm-flow-86 anomaly rows): all zero; Python I8 recomputes Tr Y and Tr Y^3 from the exported spectrum. Consistency only. |
| 5759 |  | Chern–Weil | `BLOCKED_WITH_EXACT_REASON` | Chern-Weil not computed: no non-trivial discrete connection exists on U86-BLD x FL86 (curvature-86 row 5759); dependency T5749/T5750. |
| 5760 |  | Bordism status | `BLOCKED_WITH_EXACT_REASON` | Bordism: AD-49 external tangential structure; no native Spin / Spin-Z4 input (unchanged). |
| 5761 |  | Package-core recomputation | `PROVEN_AND_IMPLEMENTED` | ledger-86 row 0: |R86| = 15 = |R85|; core atoms in every minimal P*: SEL_B, X23a, X_GAUGE, X_TENSOR; three-column counts evidence 2 / scope 2 / relabel 1. |
| 5762 |  | Register Block D operations | `PROVEN_AND_IMPLEMENTED` | 8 Block D operations registered (building-86, tits-projection-86, fibre-lift-86, holonomy-building-86, curvature-86, gauge-terminal-86, selb-building-86, tensor-terminal-86). |
| 5763 |  | Independent Python cross-check of Block D | `PROVEN_COMPUTER_ASSISTED` | Independent check: gate re-propagation I7/I9 include the Block D nodes (12/12 PASS (2.8 s)); Weyl-distance and Hom tables are integer rows re-checked by the Maven focused test. |
| 5764 |  | Typed-graph update for Block D | `PROVEN_AND_IMPLEMENTED` | Typed graph v21: distinct nodes for building geometry, projection, fibre lift, connection, curvature, holonomy and gauge terminal. |
| 5765 |  | Falsification watch for Block D | `PROVEN_AND_IMPLEMENTED` | Falsification watch: no chart/basis choice in the transport (S3 test), projection never called a fibre map (tits-projection-86 last column 0), no gauge field asserted. |
| 5766 |  | Narrative/evidence check for Block D | `PROVEN_AND_IMPLEMENTED` | Rule 24 on Block D rows (28/28 PASS). |
| 5767 |  | Statistics/comparator-isolation audit for Block D | `PROVEN_AND_IMPLEMENTED` | No target gauge group or charge enters Block D builders (verifier R7); all relative-position and loop counts reported. |
| 5768 |  | Literature provenance for Block D | `PROVEN_AND_IMPLEMENTED` | Literature: Tits (1974), Abramenko-Brown (2008), Lusztig, Kobayashi-Nomizu; no theorem step relies on them. |
| 5769 |  | Decision packet for gauge | `PROVEN_AND_IMPLEMENTED` | Gauge decision packet in GAUGE_BUILDING_S86.md: building native; projection native; fibre lift fails S1 for 4/5 fibres; no connection; X_GAUGE / X_TENSOR NO_GO_SCOPED; SEL_B filtration only. |
| 5770 | ★ | Block D summary | `PROVEN_AND_IMPLEMENTED` | Block D summary: X_GAUGE NO_GO_SCOPED[U86-BLD x FL86]; SEL_B NO_GO_SCOPED[U86-BLD] (filtration only); X_TENSOR NO_GO_SCOPED, Lorentz BLOCKED. |
