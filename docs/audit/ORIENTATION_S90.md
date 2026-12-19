# ORIENTATION — Session 90 (T6431–T6450)

**Terminal: `ORIENTATION_TORSOR[local system on the oriented-edge set]`** (AD-100 default: terminal form, not an adoption).

| task | ★ | title | status | result | evidence | limitation |
|---|---|---|---|---|---|---|
| T6431 | ★ | Typed orientation classifier (G3) | PROVEN_AND_IMPLEMENTED | typed classifier: 129 unordered / 258 oriented edges; dim z_e = 2 on 258; observables classified by typed value (multiset, per-cell, scalar) | orientation-90 #6431/#6444 | replaces the S89 hash classifier (G3) |
| T6432 | ★ | Flip action on cells | PROVEN_AND_IMPLEMENTED | FLIP_ACTS_AS[4 cells moved, 2 nonzero cells fixed, multiset preserved]: 129/129/129 of 129 edges; anomaly sums equal 129 | orientation-90 #6444 |  |
| T6433 | ★ | Compare with named operators (rule 53) | PROVEN_AND_IMPLEMENTED | the flip is realised by a compact normaliser element T with det(Ad_T\|z_e) = −1 on 258/258: it is an inner (Spin(10)) element exchanging the endpoint charges, not C (which conjugates all cells) and not P | orientation-90 #6433 | comparison with C/P/CP is structural (cell action), not a separate operation |
| T6434 | ★ | Gauge or physical? | PROVEN_AND_IMPLEMENTED | FLIP_IS_GAUGE in Spin(10): T fixes the unoriented edge and realises the reversal on every oriented edge | orientation-90 #6433 |  |
| T6435 | ★ | Native history-order candidates | NO_GO_SCOPED[eigenvalue order] | the eigenvalue order orients only under U0 and S-EIG-1, and the fold-plane orientation is invisible (258/258 sign rows) | orientation-90 #6432 |  |
| T6436 | ★ | Frame invariance of each order | PROVEN_AND_IMPLEMENTED | no order is Spin-invariant: T reverses every orientation while fixing the edge | orientation-90 #6433 |  |
| T6437 | ★ | Cycle compatibility | PROVEN_AND_IMPLEMENTED | edge graph over F_2: V 81, E 129, C 17, b_1 65; the S89 cover: line-graph edges 350, components 17, cycle rank 238 (a line-graph cycle rank, not H¹ of the orientation object) | orientation-90 #16442/#26442 |  |
| T6438 | ★ | Orientation from SPECTRAL-FLAG | CONDITIONAL[AFF] | orientation from SPECTRAL-FLAG exists only if U0 is the update; even then T reverses it (no invariant choice) | update-theorem-90 #6404 |  |
| T6439 | ★ | Orientation local system | PROVEN_AND_IMPLEMENTED | local system Or(Λ²z_e) over 129 discrete objects, overlaps 0, 2^129 sections, Spin-equivariant sections 0 | orientation-90 #6437 |  |
| T6440 | ★ | Overlap consistency (AD-100) | PROVEN_AND_IMPLEMENTED | overlap consistency is vacuous (no overlaps) and the typed observables (multiset, anomaly sums) agree in both trivialisations on 129/129 (AD-100 satisfied) | orientation-90 #6437/#6444 |  |
| T6441 |  | SRC/HT obstructions as monodromy | RECORDED | S89 odd SRC 14 and HT 13 are odd cycles of the line graph; with no overlaps they are not monodromy of Or(Λ²z_e) | orientation-90 #26442 |  |
| T6442 |  | Cascade 81/73 | RECORDED | cascade 81/73: the 8 inconsistent labels come from the line-graph labelling, not from a nontrivial local-system class | orientation-90 #26442 |  |
| T6443 |  | Orientation datum on every output | CARRIED | orientation datum on every LOCAL output (AD-92) carried from S89 | S89 |  |
| T6444 |  | Comparator per trivialisation | PROVEN_AND_IMPLEMENTED | comparator per trivialisation: orientation_assignment EXACT in each trivialisation | selection-90 #6511 |  |
| T6445 |  | ORIENT provenance test | RECORDED | ORIENT stays DECLARED: no native section (T6439) | orientation-90 #6449 |  |
| T6446 |  | One-fold chirality parity | CARRIED | one-fold chirality parity (S83 T5215) carried | S83 |  |
| T6447 |  | Reversal in the normaliser | PROVEN_AND_IMPLEMENTED | normaliser element re-certified (258 edges) | orientation-90 #6433 |  |
| T6448 |  | Lean certificate | PROVEN_COMPUTER_ASSISTED | Lean: b_1 Euler count (b1_edge_graph); the F_2 rank is checked independently in Python | formal/session90 |  |
| T6449 | ★ | ORIENTATION terminal | ORIENTATION_TORSOR[local system on the oriented-edge set] | code 3; native global orientation 0; local orientations 1 | orientation-90 #6449 | AD-100 default: torsor as terminal form, not an adoption |
| T6450 |  | Document | RECORDED | ORIENTATION_S90.md | docs/audit/ORIENTATION_S90.md |  |
