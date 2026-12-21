# PROVENANCE_S98 — provenance matrix of the 23 SST-98 input ops

| op | provenance | status (head) | assumptions | source quotes |
|---|---|---|---|---|
| `fold-rank-theorem` | DERIVED | RANK_THEOREM_R1_R4[n = 3: R1 PROVEN (2 <= q_shrink_fwd <= n-1, 1 <= q_shrink_bwd <= n-2; e | vacuum Kasner/Bianchi I; q_fold = 1 is HARD_CORE, never derived | Q98-3.7.2c, Q98-311, Q98-233 |
| `fold-bifurcation-adm` | NATIVE | REDUCTION_LINEAR_ONLY[kasner-circle-tidal: no native nonlinear ADM update equation beyond  |  |  |
| `fold-bifurcation-cluster` | EXTERNAL_THEOREM | EQUIVARIANT_BRANCHING[S3-standard: 1 axial isotropy classes, one branch each (Fix(Sigma) d | Equivariant branching lemma (Golubitsky-Stewart-Schaeffer II, XIII Thm 3.3; Cicogna 1981): hypotheses checked exactly on |  |
| `fold-bifurcation-occupancy` | SOURCE_CONDITIONAL | NATIVE_ROUTE_UNDERDETERMINED[SIGNED: box form at 0 inertia [1, 1, 0], no stationary point; | signed Weyl summand in the e_0 frame; uniform content: second moments scale as e^{2 y_i} | Q98-3.7.2a, Q98-3.7.1a |
| `fold-kk-reduce` | SOURCE_CONDITIONAL | CARRIER_PRESERVED[K_{4,1},SOURCE_CONDITIONAL[GR_BULK,KK,circle,isometry,truncation]][1 ste | compact circle x_a of fixed coordinate period; Killing (isometry) direction; retained fields independent of x_a; consist | Q98-3.7.1a, Q98-3.7.1c |
| `fold-index-family` | NATIVE | INDEX_FAMILY_NOT_DEFINED[K_{d,0} -> K_{d-1,1}: the carrier map exists (CARRIER_PRESERVED[K |  |  |
| `fold-nu-bridge` | SOURCE_CONDITIONAL | NU_TRIGGER_CONDITIONAL[RVM,k=4->3,local collapse law absent][exchange identity true, Raych | flat FLRW, pressureless matter, fixed G_4; C0 drift neglected on the 4D clock; comoving volume ~ a^3, R-MASS hoop radius | Q98-1.3a, Q98-1.3b, Q98-1.3c, Q98-2.5, Q98-OP11, Q98-519, Q98-1403 |
| `fold-cascade-recurrence` | DERIVED | CASCADE_RECURRENCE_PROVED[conditional: content-preserving quotient, r_i = A_pre/A_post, st | content preserved across the quotient (S96 T7436 branch); selection rule NOT_DEFINED declared, not native; timing branch | Q98-3.7.2c, Q98-311, Q98-1.1a |
| `q-shared-vertex-morphism` | NATIVE | GLUING_ABSENT[intertwining fails on 0 pair(s), 276 undecided][16 complexes, 17 Q component | shared fibre = same point of OG+(5,10) (Sp key equality) |  |
| `q-groupoid-holonomy` | NATIVE | GROUPOID_NOT_CONNECTED[1 certified intertwiner(s), 16 connected component(s) of the morphi |  |  |
| `q-extension-uniqueness` | NATIVE | Q_EXTENSION_NOT_DEFINED[no source Q-carrier deformation complex: Q-fibre extension classes |  |  |
| `a3-star71-analysis` | NATIVE | A3_NOT_SELECTED[missing selector: no native map from fold/Q history to star configurations |  |  |
| `a3-native-selector` | NATIVE | A3_NOT_SELECTED[missing selector: no native map fold/Q history -> star configuration; inva |  |  |
| `a3-finite-map` | NATIVE | A3_FINITE_MAP_NOT_DERIVED[no native map from the A3 filtration / star configuration to fin |  |  |
| `sm-deformation-comparator` | EXTERNAL_THEOREM | SEPARABLE[A_F: dim 24, regular trace form det != 0, inertia [11, 13, 0]; HH^k(A, M) = 0 fo | char 0: nondegenerate trace form => semisimple => separable => vanishing Hochschild cohomology in positive degree (Hochs |  |
| `sm-deformation-native` | NATIVE | NATIVE_DEFORMATION_NOT_DEFINED[no native finite spectral triple: A3_FINITE_MAP_NOT_DERIVED |  |  |
| `e8-carrier-subalgebra` | NATIVE | SUBALGEBRA_FROM_CARRIER[class 2, /S/ = 2: Psi = Phi cap span S has 6 roots, rank 2, compon |  | Q-3.7.1 |
| `e8-carrier-branching` | NATIVE | BRANCHING_ALONG_CARRIER_TORUS[class 2: 248 -> 13 weight classes of the rank-2 torus (pairi |  |  |
| `e8-g0-conjugacy` | NATIVE | E8_CARRIER_CLASSIFICATION_PARTIAL[covered: 87 W_0-classes of root-support carriers; G_0-cl | Vinberg 1979 carrier <-> orbit correspondence (external) | Q-3.7.1 |
| `e8-sm-chain` | NATIVE | EMBEDDING_NOT_DERIVED[22/87 carrier classes reach a subalgebra containing A2 + A1 (types f |  | Q-3.7.1 |
| `fold-index-free-quotient` | NATIVE | INDEX_ACTION_NOT_DEFINED[fold: S96/S97 supply a fixed-point-free fold description and a Z2 |  | Q98-1403 |
| `fold-index-boundary` | NATIVE | BOUNDARY_INDEX_NOT_DEFINED[dV: the source supplies no compact manifold-with-boundary with  |  |  |
| `sm-anomaly-derived` | NATIVE | ANOMALY_TRACES_VECTOR_LIKE[E8 carrier class 2 adjoint 248 on the carrier torus: 13 weights |  |  |

Provenance counts: DERIVED 2, EXTERNAL_THEOREM 2, NATIVE 16, SOURCE_CONDITIONAL 3
