# PROVENANCE_S93 (T6904, T6924, T6944, T6969, T6989, T7014)

Provenance codes from Java (`provenance_names`). Rule 47: class 0 resting only on PREMISE_SUPPLIED / EXPLICIT_USER_DECISION / DECLARED / TRIVIAL_WITNESS is capped to CONDITIONAL.

| task | provenance | class | label |
|---|---|---|---|
| T6886 | FINITE_COMPUTATION | PROVEN | PROVEN_AND_IMPLEMENTED[P-RET-core frozen: LOC, ASY, TRG source-quoted; ENC = AD-124 premise; SEL kept separate (P-RET+selector); typed domains DIRECT / SEQUENTIAL / UNRESOLVED, coercions 0] |
| T6887 | FINITE_COMPUTATION | PROVEN | CONSISTENT[M1 (rank-one) and M2 (cluster) satisfy LOC, ASY, TRG, ENC on 30/30 two-body states (c = 1, 2); SEL holds for both on 2772/2772 d >= 5 boxes (conditional on the tensor gate)] |
| T6888 | FINITE_COMPUTATION | PROVEN | PROVEN_AND_IMPLEMENTED[operators OUTCOME_IDENTIFIABLE / PREMISE_DETERMINED / HISTORY_ONLY; self-tests 7/7] |
| T6889 | FINITE_COMPUTATION | PROVEN | RANK_PREMISE_INDEPENDENT[P-RET-core; M1 vs M2 on all endpoint-admissible d >= 5 boxes: d = 5 462/462, d = 6 924/924 (c = 1, 2) with equal source observables and different direct rank] |
| T6890 | FINITE_COMPUTATION | PROVEN | PROVEN[minimal witness: unit d = 5 cube, r(M1) = 1, r(M2) = 2; per-axiom certificates 16/16; minimal because r <= d - 3] |
| T6891 | FINITE_COMPUTATION | PROVEN | RANK_PREMISE_INDEPENDENT[P-RET-core (M1, M2; unit 5-cube)]; RANK_PREMISE_INDEPENDENT[P-RET+selector, CONDITIONAL on the tensor gate] |
| T6892 | FINITE_COMPUTATION | PROVEN | RANK_PREMISE_DETERMINED[d = 4 by the endpoint cap r <= d - 3 = 1 (admissible direct rank 2: 0/210)]; EVENT_DECOMPOSITION_HISTORY_ONLY[direct rank-one outcome = one-stage sequential outcome 210/210] |
| T6893 | THEOREM | PROVEN | PROVEN[telescoping: direct box ratio S/(c^r(S - sum x_F)) = product of sequential ratios in every order (471996/471996, d = 3..6, c = 1, 2); balls telescope with cube fibre only (disc fibre fails n = 3..6); relaxation breaks it (unit 4-cube: direct 2 vs relaxed 4/3; endpoint-inadmissible, model only)] |
| T6894 | FINITE_COMPUTATION | PROVEN | EVENT_DECOMPOSITION_HISTORY_ONLY[direct record outcome = sequential realisation outcome 131292/131292; admissible realisation: c = 1 all, c = 2 d3 96/252, d4 403/2100, d5 262/11550, d6 230/51744] |
| T6895 | FINITE_COMPUTATION | PROVEN | OUTCOME_MAPS[O_ev: 0 colliding keys (d = 5, 6; c = 1, 2); O_term with tau_relax before tau_retrig: 0 collisions, 0 undecided; O_term with tau_relax after tau_retrig: colliding keys in every (d, c) (d = 5, c = 1: 65), witness in row 16895] |
| T6896 | FINITE_COMPUTATION | CONDITIONAL | RANK_OUTCOME_IDENTIFIABLE[O_ev; O_term under tau_relax < tau_retrig] / RANK_OUTCOME_NONIDENTIFIABLE[O_term under tau_relax > tau_retrig; witness]; ordering symbolic (AD-133) |
| T6897 | FINITE_COMPUTATION | CONDITIONAL | RANK_OUTCOME_ORDERING_DEPENDENT[outcome-fibre rank criterion holds iff relaxation precedes re-trigger; not inferred from relaxation non-triviality] |
| T6898 | FINITE_COMPUTATION | BLOCKED | ROUTE_AUDIT[deformation space ABSENT; second variation stated as a condition only (CCDR para 72); cubic, quartic, mode -> direction map ABSENT] |
| T6899 | THEOREM | PROVEN | PROVEN[K4: m = n is the dilation, excluded by sum s = 0 (n = 2..6); axial branches p and n - p on one line with opposite sign; tr A^3 = p(n-p)(n-2p)n t^3 (15/15)] |
| T6900 | THEOREM | UNDERDETERMINED | UNDERDETERMINED[cubic sign: no source coefficient; oblate / prolate branches exchanged by t -> -t] |
| T6901 | FINITE_COMPUTATION | BLOCKED | BLOCKED[no one-trigger chi_(D,r); AD-122 post-chi is a cascade criterion (Rule 84); chi_k defined for k -> k-1 only] |
| T6902 | FINITE_COMPUTATION | PROVEN | RANK_PREMISE_INDEPENDENT[P-RET-core + relaxation rule, both orderings: M1 and M2 certificates 4/4 each, direct rank differs] |
| T6905 | FINITE_COMPUTATION | UNDERDETERMINED | RANK_UNDERDETERMINED[premise-independent on d >= 5 (M1, M2); endpoint-determined at d = 4; outcome-identifiable only with relaxation before re-trigger (AD-133 symbolic); dynamical and information routes absent] |
| T6906 | PREMISE_SUPPLIED | CONDITIONAL | SOURCE_FRAME_AT_TRIGGER[S_x = span(e_1..e_(k-1)) of the para-116 adapted frame, time-free, not boost-invariant; distribution over U = AD-130 premise (PENDING_DEFAULT_YES)] |
| T6907 | PREMISE_SUPPLIED | CONDITIONAL | CANDIDATE_LOCAL_MAP[collar F = x - phi P_E x: continuous (boundary jump^2 0 vs S92 sharp cutoff 32); identity outside U; projection on the core (AD-134)] |
| T6908 | FINITE_COMPUTATION | PROVEN | PROVEN[DF = I - phi P_E - (P_E x) (x) grad phi: exact quadratic remainder 7074/7074; Lipschitz bound 116714/116714; varying-plane first-order term 132/132] |
| T6909 | FINITE_COMPUTATION | PROVEN | PROVEN[F_# affine, Dirac, mass-preserving; not volume-preserving (det DF = 0 on the core, != 1 at every transition point); deviation (1 - phi)\|P_E x\| exact 2358/2358] |
| T6910 | PREMISE_SUPPLIED | CONDITIONAL | CANDIDATE_LOCAL_MAP[AD-134: continuous collar with exact derivative; no source map] |
| T6911 | FINITE_COMPUTATION | PROVEN | PROVEN[same-E charts compatible on the core iff P_E(c1 - c2) = 0: 3/6 = predicted 3] |
| T6912 | THEOREM | PROVEN | PROVEN[component formula verified (6 cases); commuting projections alone insufficient (orthogonal non-invariant collars 204/380); sufficient: P1P2 = P2P1, phi_i o F_j = phi_i, P1P2(c1 - c2) = 0 (cases 3, 6: all points commute)] |
| T6913 | FINITE_COMPUTATION | PROVEN | PROVEN[order dependence witnesses in 4 non-commuting cases: \|F1F2x - F2F1x\|^2 > 0, residue attribution differs] |
| T6914 | FINITE_COMPUTATION | PROVEN | PROVEN[both orders: equal masses and equal total residue; supports and attributions differ outside the commuting class] |
| T6915 | FINITE_COMPUTATION | BLOCKED | BLOCKED_WITH_EXACT_REASON[no pointwise chi field in the source (chi_k is a region functional); a global post ratio is not a local exclusion law] |
| T6916 | FINITE_COMPUTATION | CONDITIONAL | RETRIGGER_ADMISSIBLE_GLOBAL_ONLY[c = 1: boxes 756/756, balls 1/4; c = 2: boxes 187/756, balls 0/4; no local criterion] |
| T6917 | FINITE_COMPUTATION | PATH_DEPENDENT_OR_NO_GO | ASYNC_ORDER_DEPENDENT[overlapping supports outside the commuting class] + OVERLAP_COMMUTES[commuting projections, mutually invariant collars, P1P2(c1 - c2) = 0]; exclusion BLOCKED |
| T6918 | FINITE_COMPUTATION | PROVEN | PROVEN[triple overlaps: commuting class 2028/2028 points with 6 equal orders; generic 0/1872 (up to 6 outcomes); total residue order-independent, 6 attributions] |
| T6919 | PREMISE_SUPPLIED | CONDITIONAL | CONDITIONAL[S_active + S_residue = S_total over 6 orders 64/64 (AD-124 premise)] |
| T6920 | FINITE_COMPUTATION | PROVEN | PROVEN[curved first-order error \|F_var - F_fix\| <= 2 kappa \|x\|^2 (1058/1058); S92 global projection = GLOBAL_EUCLIDEAN_MODEL] |
| T6921 | FINITE_COMPUTATION | PROVEN | REGRESSION[S92 local-update-92 reproduced: read sets 4, idempotent, overlaps 8/21 commute] |
| T6922 | THEOREM | CONDITIONAL | CONDITIONAL[update theorem: affine, weak*, Dirac for a fixed continuous collar; state-dependent F remains a hypothesis] |
| T6925 | PREMISE_SUPPLIED | CONDITIONAL | CANDIDATE_LOCAL_MAP[continuous collar (AD-134), exact DF; overlaps commute iff projections commute, collars invariant and P1P2(c1 - c2) = 0; ASYNC_ORDER_DEPENDENT outside; exclusion BLOCKED] |
| T6926 | EXPLICIT_USER_DECISION | CONDITIONAL | CAPACITY_REINDEXED[A_(D-2)/(4 G_D) dimensionless after the D = k reindex (AD-121); literal source exponent 1] |
| T6927 | PREMISE_SUPPLIED | CONDITIONAL | POST_CAPACITY_CONDITIONAL[KK premises: fibre topology, normalisation, area law in D - r] |
| T6928 | FINITE_COMPUTATION | NOT_DERIVED | DIRECT_RANK_CAPACITY_NOT_DERIVED[missing: one-trigger cross-rank functional, residual-boundary entropy, S partition] |
| T6929 | PREMISE_SUPPLIED | CONDITIONAL | CONDITIONAL[S-conservation is the AD-124 premise; no source quote] |
| T6930 | FINITE_COMPUTATION | NOT_DERIVED | NOT_DERIVED[f_j is a transfer fraction only; residual boundary entropy not native] |
| T6931 | PREMISE_SUPPLIED | CONDITIONAL | CONDITIONAL[KK by topology (c = 1 S^1, c = 2 S^1/Z2): area ratio at G_(D-r) = G_D/(c^r prod l) equals S/(c^r(S - sum x)) on 149184/149184] |
| T6932 | THEOREM | PROVEN | PROVEN[ball rho_n: c = 1 above 1 only at n = 2, marginal at n = 3, below for n = 4..6; c = 2 below 1 for n = 2..6; box first stages subthreshold: c = 1 none, c = 2 d3 36/84, d6 878/924] |
| T6933 | FINITE_COMPUTATION | PROVEN | PROVEN[Path D irreducibility by topology: c = 1 none; c = 2 irreducible iff 2 x_a < S and 2 x_b < S (d = 4 1026/1260, d = 5 4376/4620); d = 4 rank 2 endpoint-inadmissible] |
| T6934 | FINITE_COMPUTATION | PROVEN | SOURCE_CONTRACTION[U_a = int [rho + (c_W/G_k) W_k] omega_a, omega_a = M_aa/tr M (paras 122, 123), a-a component in the para-116 adapted frame] |
| T6935 | THEOREM | PROVEN | PROVEN[read in every orthonormal frame, polarisation reconstructs U_ab = int w M_ab/tr M uniquely (18/18, n = 2..4); from one frame not unique (witness)] |
| T6936 | FINITE_COMPUTATION | PROVEN | PROVEN[signed controls: [[3/2,-1/2],[-1/2,3/2]] PD, diag(1,-2) not PSD, positive measure PD; quadratic-form identity 49/49 each] |
| T6937 | PREMISE_SUPPLIED | CONDITIONAL | TENSOR_FRAME_LABELLED[STRICT] + TENSOR_EXTENSION[X-UTENSOR] |
| T6938 | FINITE_COMPUTATION | UNDERDETERMINED | ANISOTROPY[rank-2 sources: matter M_ab, tidal; Weyl, residue, extrinsic as scalars; no source fixes the cubic sign] |
| T6939 | FINITE_COMPUTATION | PROVEN | CLUSTER_RULE_REFUTED_AT_ISOTROPY[U = cI: mult(lambda_min) = n gives r = n, endpoint-inadmissible n = 2..6] |
| T6940 | THEOREM | PROVEN | OP19_CORRECTED[S92 table rows (d, r): (3,1) 38/84, (3,2) 7, (4,1) 77, (4,2) 67, (4,3) 7; d = 3, r = 1 theorem: equal iff b^2 > ac or a = b = c (84/84 rows match)] |
| T6941 | FINITE_COMPUTATION | PROVEN | OP19_REGIONS[d = 4: r = 1 77/210, r = 2 67; d = 5: r = 1 265/462, r = 2 228, r = 3 114; C(d, r) - 1 polynomial inequalities per box; endpoint label per row] |
| T6942 | EXTERNAL_COMPARATOR | CONDITIONAL | PROVEN_MODULO[ellipsoid class: ellipse perimeter monotonicity (EXTERNAL)] + PROVEN[corner simplex: right-triangle lemma]; both reproduce 38/84 |
| T6943 | FINITE_COMPUTATION | PROVEN | PROVEN[generic point data: isoperimetric undefined; r = n - 1 vacuous (I_1 = 2, 84 tied boxes)] |
| T6945 | PREMISE_SUPPLIED | CONDITIONAL | CAPACITY_TRIAD[pre REINDEXED (AD-121); post CONDITIONAL (KK); direct NOT_DERIVED; AD-124 premise] + TENSOR_FRAME_LABELLED + OP19 corrected |
| T6946 | FINITE_COMPUTATION | PROVEN | CATALOGUE[84 stars: 13 one-line (NPU), 71 multi-line, 9 S77 degree-six; S83 two-patch (4 labels) included] |
| T6947 | FINITE_COMPUTATION | PROVEN | PROVEN[SL5 acts diagonally through the Levi of the unselected stabiliser; fixed before any line selection; realisation / relabelling invariance 28/28] |
| T6948 | FINITE_COMPUTATION | PROVEN | INCIDENCE_INVARIANTS[58 multi-line stars with meeting label planes, 13 pairwise disjoint]; SL5 bracket-ring generators NOT_COMPUTED |
| T6949 | THEOREM | PROVEN | NATIVE_LINEARISATION_DERIVED[Plucker O(1) from the P7 label; S_k forces symmetric weights; SL5 has no characters; no inserted coefficient] |
| T6950 | FINITE_COMPUTATION | PROVEN | PROVEN[Hilbert-Mumford excess on all 84 stars (worst one-parameter subgroup of the family)] |
| T6951 | THEOREM | PROVEN | GIT_LOCUS[one-line locus unstable for every k (excess 6k at W = U; 13/13); multi-line destabilised 68/71, 3 without a family witness] |
| T6952 | THEOREM | PROVEN | PROVEN[no one-line star is polystable] |
| T6953 | FINITE_COMPUTATION | CONDITIONAL | PARTIAL[multi-line excluded 68/71; the rest not certified] |
| T6954 | THEOREM | PATH_DEPENDENT_OR_NO_GO | GIT_LOCUS_MISMATCH[the A3 (one-line) locus is unstable: semistable 0/13] |
| T6955 | FINITE_COMPUTATION | PROVEN | PROVEN[stability closed under realisation and relabelling 28/28] |
| T6956 | THEOREM | PROVEN | PROVEN[VGIT: for every positive weight vector the one-line locus is unstable (39/39)] |
| T6957 | THEOREM | PATH_DEPENDENT_OR_NO_GO | GIT_LOCUS[mismatch: Route A does not select A3] |
| T6958 | FINITE_COMPUTATION | PROVEN | TYPED_INCIDENCE[84 points, 360 label planes, 360 incidences] |
| T6959 | FINITE_COMPUTATION | PROVEN | REGRESSION[S83 two-patch (fold-pair-83 mode 3) carried: 4 labels] |
| T6960 | THEOREM | PROVEN | PROVEN[unique closed SL5-orbit in Gr(2,5)^k is the diagonal: Borel-fixed configurations all diagonal (k = 1..3)] |
| T6961 | THEOREM | NOT_DERIVED | CLASSIFICATION_ONLY[closed orbit = one-line locus = maximum isotropy (S78 selector, Rule 90); not forced] |
| T6962 | THEOREM | PROVEN | PROVEN[local A3 condition: equal N(y) on a patch; on a label-free overlap the compatibility conditions are vacuous] |
| T6963 | FINITE_COMPUTATION | PROVEN | COUNTERMODEL[S83 two-patch: both patches A3, union not A3, dim N1 cap N2 = 1, overlap carries no label] |
| T6964 | THEOREM | PROVEN | PROVEN[gluing: equality of N is transitive, label-sharing patches glue (66/66); the native cover does not force label-sharing overlaps] |
| T6965 | FINITE_COMPUTATION | NOT_DERIVED | A3_PREMISE[countermodel: S83 two-patch] |
| T6966 | FINITE_COMPUTATION | UNDERDETERMINED | CROSS_ROUTE[GIT: one-line unstable; closed orbit: selects one-line by classification only; gluing: only along label-sharing overlaps; no common forcing] |
| T6967 | FINITE_COMPUTATION | UNDERDETERMINED | P7_UNCHANGED[A3 remains a premise; P* unchanged] |
| T6970 | FINITE_COMPUTATION | NOT_DERIVED | A3_PREMISE[GIT polarity mismatch; closed orbit = maximum isotropy (Rule 90); gluing countermodel] |
| T6971 | FINITE_COMPUTATION | PROVEN | PROVEN[typing: S_x real (AD-130), L_x complex with sigma; L cap sigma L = 0 at 81/81] |
| T6972 | PREMISE_SUPPLIED | CONDITIONAL | CONDITIONAL_CONSTRUCTION[pi_L(span_C(iota u, iota v)): real-injective at 81/81; requires an embedding iota: S_x -> sigma-real form (none native)] |
| T6973 | FINITE_COMPUTATION | PROVEN | PROVEN[U(5)-equivariant: 18/18] |
| T6974 | FINITE_COMPUTATION | NOT_DERIVED | Q_NOT_DERIVED[recovery without Q 0/129; 129/129 only with Q supplied (circular)] |
| T6975 | THEOREM | PROVEN | PROVEN[incidence fibre: L containing a fixed isotropic line form a 6-dimensional locus of OG+(5,10) (dim 10); not a point] |
| T6976 | FINITE_COMPUTATION | PROVEN | PROVEN[dim(L cap E_C) <= 1 for real 2-planes E (max 1 over 54); never a 2-plane] |
| T6977 | FINITE_COMPUTATION | PATH_DEPENDENT_OR_NO_GO | HOM_NO_GO[linear: Hom_(so(n) x u(5))(C^n, C^5) = 0, n = 2..4] |
| T6978 | FINITE_COMPUTATION | PATH_DEPENDENT_OR_NO_GO | HOM_NO_GO[bilinear: Lambda^2 -> Lambda^2 C^5 0, Sym^2 -> Sym^2 C^5 0, Sym^2 -> End C^5 1 (delta -> id, no 2-plane); n = 2..4] |
| T6979 | FINITE_COMPUTATION | PATH_DEPENDENT_OR_NO_GO | HOM_NO_GO[no native SO(n) -> U(5) homomorphism: linear and bilinear maps vanish]; Clifford / projection CONDITIONAL on iota; incidence fibre dim 6 |
| T6980 | FINITE_COMPUTATION | PROVEN | PROVEN[native operator family: J_x at 81 vertices; projection transport invertible on 127/129 edges] |
| T6981 | FINITE_COMPUTATION | PROVEN | PROVEN[Pfaffian / OG+ family parity constant: 81/81 (16 complexes)] |
| T6982 | FINITE_COMPUTATION | PROVEN | PROVEN[det-holonomy: triangles 92 positive, 2 zero, 0 negative, 0 non-real (of 94); fundamental cycles 61 positive, 4 zero (of 65)] |
| T6983 | FINITE_COMPUTATION | PROVEN | PROVEN[native sign equals the SAME_ROLE monodromy -1 on 0/94 triangles] |
| T6984 | FINITE_COMPUTATION | PROVEN | PROVEN[sigma involutive; sigma L cap L = 0 at 81/81; sigma-induced cocycle constant] |
| T6985 | FINITE_COMPUTATION | NOT_DERIVED | NOT_REPRODUCED[SAME_ROLE -1 from native candidates: 0/94] |
| T6986 | FINITE_COMPUTATION | NOT_DERIVED | ORIENTATION_NOT_DERIVED[native determinant line real-positive on every cycle; SAME_ROLE -1 not reproduced; w1 = 0 (no global obstruction)] |
| T6991 | PREMISE_SUPPLIED | CONDITIONAL | CONDITIONAL[tautological rank-5 bundle native (81/81 fibres); reduction to P_ell needs A3 (premise)] |
| T6992 | FINITE_COMPUTATION | PROVEN | PROVEN[projection transitions pi_y\|L_x: invertible 127/129, h-isometric 0/129] |
| T6993 | FINITE_COMPUTATION | PATH_DEPENDENT_OR_NO_GO | BUNDLE_COCYCLE[fails: holonomy != id on 94/94 triangles; dim ker(hol - 1) = 3 on 60] |
| T6994 | FINITE_COMPUTATION | PATH_DEPENDENT_OR_NO_GO | CONNECTION_NATIVE_NO_GO[transport chart-independent but path-dependent and non-unitary] |
| T6995 | FINITE_COMPUTATION | PROVEN | PROVEN[holonomy != S86 identity transport on all triangles; non-unitary, so not in the twisted W(D5) comparator (AD-114 PARTIAL)] |
| T6996 | PREMISE_SUPPLIED | CONDITIONAL | CONDITIONAL[fermion bundle Lambda^even of the rank-5 bundle: 1 + 10 + 5 = 16; G_SM action needs the P_ell reduction (A3 premise)] |
| T6997 | FINITE_COMPUTATION | CONDITIONAL | SPLIT_EDGEWISE[spectral projection of pi_x pi_y \|L_x: N + Q on 129/129 edges]; vertex level FILTRATION_ONLY (vertex-canonical 24/74) |
| T6998 | FINITE_COMPUTATION | PATH_DEPENDENT_OR_NO_GO | NO_GO[scoped, AD-116: cocycle fails, transport path-dependent and non-unitary] |
| T6999 | PREMISE_SUPPLIED | CONDITIONAL | CONDITIONAL[H_F = W + Wbar (dim 32); W six sectors (1,1)_0, (3b,1)_-2/3, (3,2)_1/6, (1,1)_1, (1,2)_-1/2, (3b,1)_1/3, Y matched 16/16; selected stabiliser = A3 premise; Lorentz / Clifford part not native] |
| T7000 | THEOREM | PROVEN | PROVEN[J^2 = +1, J Gamma = -Gamma J: KO-dimension 6 mod 8 (unique)] |
| T7001 | FINITE_COMPUTATION | PROVEN | PROVEN[A_F = algebra generated by G_SM on W: dim 60, 6 simple components; order zero fails for pi = a + abar (witness), holds for pi = a + 0] |
| T7002 | FINITE_COMPUTATION | NOT_DERIVED | NOT_DERIVED[gauge-invariant Gamma-odd D: dim 1 (singlet Majorana); first-order admissible with unital A_F: 0, so D_F = 0 as in S74] |
| T7003 | FINITE_COMPUTATION | NOT_DERIVED | HIGGS_FROM_FLUCTUATION NOT_DERIVED[doublets 0; Majorana fluctuation span 1 (singlet)] |
| T7004 | FINITE_COMPUTATION | BLOCKED | BLOCKED_WITH_EXACT_REASON[commutant of G_SM on C^5 has dim 2 (X, Y); X equal on triplet and doublet; no native projector] |
| T7005 | FINITE_COMPUTATION | PROVEN | YUKAWA_HOM[21 sector pairs; 4 doublet couplings (nubar L, ubar Q, Q dbar, ebar L); 7 colour-triplet couplings not excluded] |
| T7006 | FINITE_COMPUTATION | NOT_DERIVED | DF_NONZERO NOT_DERIVED; HIGGS_FROM_FLUCTUATION NOT_DERIVED; YUKAWA_HOM computed |
| T7007 | THEOREM | PROVEN | PROVEN[Fl(1,2;5) -> Gr(2,5), fibre P(U) = P^1; 63 distinct label planes over 84 stars; non-constant only through the label plane] |
| T7008 | THEOREM | PROVEN | PROVEN[native fibre twists: ell O(-1) h0 0, Plucker pullback O(0) h0 1, ell* O(1) h0 2; none chosen for its index] |
| T7009 | THEOREM | NOT_DERIVED | INDEX_NE_KERNEL[chi(Gr(2,5), O(k)) = 1, 10, 50, 175; fibre kernels {0, 1, 2}; no kernel theorem identifies a family count] |
| T7010 | THEOREM | UNDERDETERMINED | PROVEN[End_G(W) = C^6; Ext^1 = 0 (Whitehead); no canonical multiplicity space of forced dimension] |
| T7011 | FINITE_COMPUTATION | PROVEN | CONSTRAINTS_ONLY[per generation Y^3 = 0, Y = 0, SU3^2 Y = 0, SU2^2 Y = 0; no constraint on m] |
| T7012 | FINITE_COMPUTATION | UNDERDETERMINED | FAMILY_UNDERDETERMINED[missing kernel theorem] |
| T7016 | THEOREM | PROVEN | CLASSIFICATION[stratum -> layer: k = 1 supports A3 only (S83 irrelevance lemma); k >= 2 field / family deferred] |
| T7017 | EXTERNAL_COMPARATOR | BLOCKED | BLOCKED_WITH_EXACT_REASON[explicit g1 x g1 -> g2 bracket needs Q(zeta_5) arithmetic]; Cartan dim 2 MODULO Springer, degree product 600 |
| T7020 | THEOREM | PROVEN | PROVEN[E8 = sl5 + sl5 + 4 x (C^5 (x) Lambda^2 C^5): 48 + 4 x 50 = 248; Lambda^2 C^5 a factor of every g_i] |
| T7021 | FINITE_COMPUTATION | PROVEN | CLASSIFICATION_WITH_LAYER_SUPPORT[not a selector (Rule 90)] |
| T7022 | FINITE_COMPUTATION | UNDERDETERMINED | CROSS_MATRIX[B: rank-2 identifiable only with relaxation first; C: candidate local map; F: native iota 0 => no rank-2 result feeds a typed Q construction] |
| T7024 | EXTERNAL_COMPARATOR | NOT_DERIVED | COMPARATOR_v2.5[S92 rows (holonomy partial; structure group, orientation, family, non-abelian residual NOT_DERIVED) + bundle NO_GO, spectral triple partial (H_F, KO 6), family kernel NOT_DERIVED] |
| T7025 | THEOREM | UNDERDETERMINED | SST93_STRICT[RANK_IDENTIFIABILITY=2, LOCAL_MAP=1, CAPACITY=1, A3=2, Q_CARRIER=2, ORIENTATION=2, BUNDLE_CONNECTION=2, SPECTRAL_TRIPLE=2, FAMILY=2] => SM_STRUCT_CONDITIONAL_GRAPH_ONLY[P*] |
| T7026 | EXPLICIT_USER_DECISION | UNDERDETERMINED | SST93_SPLIT_ALL[RANK_IDENTIFIABILITY=2, LOCAL_MAP=1, CAPACITY=1, A3=2, Q_CARRIER=2, ORIENTATION=2, BUNDLE_CONNECTION=2, SPECTRAL_TRIPLE=2, FAMILY=2] => SM_STRUCT_CONDITIONAL_GRAPH_ONLY[P*] (AD-85 pending; separate) |
| T7027 | FINITE_COMPUTATION | PROVEN | GATE_V28[7/7 synthetic cases over 9 layers; 3 negative controls rejected] |
| T7028 | FINITE_COMPUTATION | PROVEN | DIAGRAM_FROM_T_VERDICTS[11 arrows; worst class over sources] |
| T7029 | FINITE_COMPUTATION | PROVEN | STAR_DISCIPLINE[122/122 star tasks of Blocks B-H with computed verdicts; violations 0; writer completes T7018, T7019, T7023, T7035-T7037 and Block A] |
