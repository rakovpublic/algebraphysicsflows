# PROVENANCE_S92 (T6734, T6758, T6783, T6808, T6854)

Provenance codes from Java (`provenance_names`). Rule 47: class 0 resting only on PREMISE_SUPPLIED / EXPLICIT_USER_DECISION / DECLARED / TRIVIAL_WITNESS is capped to CONDITIONAL.

| task | provenance | class | label |
|---|---|---|---|
| T6716 | FINITE_COMPUTATION | PROVEN | PROVEN_AND_IMPLEMENTED[8 typed objects; rank read from the event record; Q and E_coll distinct types; spatial distribution S_x = AD-130 premise] |
| T6717 | FINITE_COMPUTATION | PROVEN | PROVEN_AND_IMPLEMENTED[local event F_{U,E,c}: reads (K, mu, M, h); idempotent on 2000/2000 LCG atoms] |
| T6718 | EXPLICIT_USER_DECISION | CONDITIONAL | CONDITIONAL[rank-r measure update = F_# for global linear F (exact on 2000 atoms); local F_{U,E,c} discontinuous across dU (jump^2 = 32): weak* continuity and DIRAC (AD-104 / AD-113) remain premises] |
| T6719 | THEOREM | PROVEN | PROVEN[composition = quotient V -> V/E1 -> V/(E1+E2), ker = E1 + E2 (40/40); orthogonal-projector product equals P_(E1+E2)perp only for E2 in E1perp (42/42; non-orthogonal 0/38); R^2 counterexample (-1/2, 1/2)] |
| T6720 | DECLARED | PROVEN | PROVEN[3 disjoint event classes DIRECT / SEQUENTIAL / UNRESOLVED_SEQUENTIAL; unresolved keeps all records] |
| T6721 | FINITE_COMPUTATION | PROVEN | PROVEN[outcome (AD-126) and history equivalence separate: d = 4 boxes 1260 direct rank-2 records, 10080 sequential histories, 5040 outcome-equivalent pairs, 0 history-equivalent] |
| T6722 | FINITE_COMPUTATION | PROVEN | PROVEN[irreducibility is relative to outcome equivalence: under history equivalence all 1260 direct records would be irreducible (tautology, rejected); under outcome equivalence 0 (c = 1)] |
| T6723 | FINITE_COMPUTATION | PROVEN | PROVEN[outcome reduction lemma: residual body, orientation, residue factor, intermediate admissibility, stabiliser; each necessary (single-invariant witnesses 5/5)] |
| T6724 | THEOREM | PROVEN | PROVEN[forgetting map (eps, sigma) -> prod eps sgn sigma: equal fibres r! 2^(r-1), r = 1..4; non-orthogonal frames by det sign] |
| T6725 | THEOREM | PROVEN | CHIRALITY_SCOPED[one retained bit (orientation of Lambda^r E); physical chirality not claimed] |
| T6726 | FINITE_COMPUTATION | PROVEN | PROVEN[direct and sequential residual stabilisers equal on boxes d = 3..6 (1680/1680); ball O(r) x O(n-r) candidate check only] |
| T6727 | THEOREM | PROVEN | PROVEN[N_events <= R_total on all compositions R <= 6; equality iff all events rank one] |
| T6728 | THEOREM | UNDERDETERMINED | UNDERDETERMINED[section 9: per-level and per-event n_peaks bounds differ for a rank-2 event; no universal inequality] |
| T6729 | THEOREM | PROVEN | PROVEN[endpoint r <= D - 4 = d - 3 is the only cap (Rule 80); d = 3: none, d = 4: r = 1, d = 5: r <= 2, d = 6: r <= 3] |
| T6730 | DECLARED | PROVEN | PROVEN[two trigger types (direct chi_D for rank r; post-fold chi^(j)); not identified] |
| T6731 | FINITE_COMPUTATION | PROVEN | PROVEN[overlaps: 8/21 direction pairs commute (orthogonal or equal only); same-E charts compatible 3/6] |
| T6732 | DECLARED | PROVEN | PROVEN[cascade semantics: two-stage cascade has m_cascade 2, r_direct none, N_events 2, n_retrig 1 (Rule 77)] |
| T6736 | FINITE_COMPUTATION | NOT_DERIVED | NO_NATIVE_STABILITY_FUNCTIONAL[chi, I_k, F[dV], U_a, M_ab defined; none has a fold-deformation variation] |
| T6737 | THEOREM | CONDITIONAL | CANDIDATE_FAMILY[volume-preserving log-extent thinning; Hessian of (sum e^-s)^n at the cube = n^n on traceless directions, multiplicity n - 1, positive definite (n = 2..6)] |
| T6738 | FINITE_COMPUTATION | NOT_DERIVED | NO_STABILITY_OPERATOR[missing: fold-deformation space, coefficients, mode-to-direction map] |
| T6739 | THEOREM | PROVEN | SYMMETRY_FORCED_MULTIPLICITY[candidate eigenvalue multiplicity n - 1 forced by B_n (commutant dim 1); multiplicity is not rank (Rule 74)] |
| T6740 | FINITE_COMPUTATION | PROVEN | GENERICITY[ties: TS89 d = 3 boxes 49/84 (lattice), LCG 0/3994; codimension-2 crossing rule EXTERNAL_COMPARATOR only] |
| T6741 | THEOREM | CONDITIONAL | CONDITIONAL_ISOTROPY[B_n-invariant symmetric tensors = c I (n = 2..6); isotropic U only if all anisotropy sources vanish] |
| T6742 | DECLARED | UNDERDETERMINED | ANISOTROPY_REGENERATED[matter M_ab and tidal terms are rank-2 tensors; Weyl, extrinsic and residue enter as scalars; coefficients not in source] |
| T6743 | FINITE_COMPUTATION | PROVEN | PROVEN[isotropy lattice: B_p1 x ... x B_pk, fixed dimension in Sym^2_0 = k - 1 for all 28 partitions n <= 6] |
| T6744 | FINITE_COMPUTATION | PROVEN | PROVEN[cubic coefficient tr A^3 = p(n-p)(n-2p)n on axial lines; vanishes iff n = 2p; identically zero for n = 2] |
| T6745 | FINITE_COMPUTATION | PROVEN | PROVEN[quartic invariants (tr A^2)^2, tr A^4 dependent for n <= 3, independent for n >= 4] |
| T6746 | THEOREM | UNDERDETERMINED | BRANCH_TO_RANK_NOT_DETERMINED[amplitude sign selects n - p or p; the isotropy subgroup does not fix r] |
| T6747 | THEOREM | CONDITIONAL | CANDIDATE_HESSIAN[exact eigenstructure on all grid points; strict minima only m = 1 (gamma > 2 beta) or m = n (gamma < 2 beta); interior 2 <= m <= n-1 never strict; violations 0] |
| T6748 | PREMISE_SUPPLIED | CONDITIONAL | CANDIDATE_DYNAMICS[AD-123: selected mode counts {1, n} only; beta, gamma not native] |
| T6749 | DECLARED | UNDERDETERMINED | UNRESOLVED_SEQUENTIAL[closely spaced crossings with equal symbolic tau_local keep all records] |
| T6750 | THEOREM | NOT_DERIVED | MODE_TO_DIRECTION_ABSENT[m = n mode is the dilation (kernel 1); no native mode-to-direction map] |
| T6751 | EXTERNAL_COMPARATOR | PROVEN | EXTERNAL_COMPARATOR[Zel'dovich-type collapse counting stated with assumptions; not native] |
| T6752 | FINITE_COMPUTATION | PROVEN | PROVEN[ties: TS89 d3 49/84, d4 175/210, LCG 0/3994, W90 0] |
| T6753 | FINITE_COMPUTATION | PATH_DEPENDENT_OR_NO_GO | OP19_COUNTERMODEL[(1,1,10): I_2^2 242/5 vs 16] |
| T6754 | FINITE_COMPUTATION | PROVEN | WITNESS[(1,1,1,2): lambda_min multiplicity 3, cluster rank 3, endpoint-inadmissible in d = 4] |
| T6755 | DECLARED | PROVEN | PROVEN[six quantities per candidate branch kept separate] |
| T6759 | THEOREM | NOT_DERIVED | PATH_A_TERMINAL[NO_STABILITY_OPERATOR natively; CANDIDATE_DYNAMICS (AD-123) selects m in {1, n}; mode-to-direction absent => no native rank] |
| T6761 | PREMISE_SUPPLIED | CONDITIONAL | TENSOR_GATE[source defines diagonal U_a only; U_ab CANDIDATE extension (AD-129); symmetric and finite; PSD on frozen w = 1 models 4204/4204; PSD for signed w not established] |
| T6762 | THEOREM | PROVEN | PROVEN[Ky Fan on boxes: coordinate minimum = sum of r smallest eigenvalues on all (box, r), d = 3..6] |
| T6763 | THEOREM | PROVEN | PROVEN[Ky Fan: min over Gr(r, n) of tr(P_E U) = lambda_1 + ... + lambda_r; Rayleigh certificates on 3994/3994 LCG] |
| T6764 | THEOREM | PROVEN | PROVEN[unique minimiser iff lambda_r < lambda_(r+1): unique 3808/3808, ties consistent 3458/3458] |
| T6765 | THEOREM | PROVEN | PROVEN[nesting: Ky Fan subspaces form the eigenflag on simple-spectrum states (3994/3994 LCG)] |
| T6766 | THEOREM | UNDERDETERMINED | RANK_SUPPLIED[Ky Fan selects E given r; increments lambda_r monotone for PSD U, not for indefinite U; r is not selected] |
| T6767 | FINITE_COMPUTATION | PROVEN | PROVEN[correlation witnesses: best coordinate pair differs from the Ky Fan plane on 3994/3994 LCG (strict 3994); W90 1] |
| T6768 | FINITE_COMPUTATION | UNDERDETERMINED | NOT_COMPARABLE[raw isoperimetric across ranks always picks m = 1 (I_1 = 2) on all boxes; not a rank law] |
| T6769 | THEOREM | UNDERDETERMINED | NOT_DIMENSIONLESS[log-det carries L^(2r); within-rank minimiser = Ky Fan on 798/798 boxes] |
| T6770 | FINITE_COMPUTATION | UNDERDETERMINED | CANDIDATE_DIFFERS[fourth-moment coordinate minimiser differs from Ky Fan coordinate plane on 275/3994 LCG] |
| T6771 | PREMISE_SUPPLIED | CONDITIONAL | NO_CROSS_RANK_CURRENCY[only chi_(D-r) is comparable across r, conditional on AD-122 KK] |
| T6772 | FINITE_COMPUTATION | PROVEN | PROVEN[chi compatibility: argmax rho^dir_r = Ky Fan minimiser set on all (box, r), d = 3..6] |
| T6773 | FINITE_COMPUTATION | PATH_DEPENDENT_OR_NO_GO | GENERALISED_OP19_FAILS[argmin U_r != argmin I_(n-r) on 196/196 (box, r); countermodel (1,1,10)] |
| T6774 | THEOREM | PROVEN | PROVEN[slab limit: A/V after direct = after sequential] |
| T6775 | PREMISE_SUPPLIED | CONDITIONAL | CLUSTER_CANDIDATE[U = cI gives r = d: endpoint-inadmissible] |
| T6776 | PREMISE_SUPPLIED | CONDITIONAL | CLUSTER_RULE_CANDIDATE[r = mult(lambda_min): generic LCG simple 3994/3994 (r = 1); ELL92 with designed axis ties simple 15/27); boxes d4 r = 1/2/3/4: 126/56/21/7] |
| T6777 | FINITE_COMPUTATION | PROVEN | PROVEN[J3 extent sets = S89 history classes: d3 35/21/28, d4 70/56/84 (unique/order-only/different)] |
| T6778 | FINITE_COMPUTATION | PROVEN | PROVEN[actual U spectrum: box eigen-pattern = extent ties (diagonal U); generic simple LCG 3994/3994; extent strata are not occupancy-spectrum strata off boxes] |
| T6779 | THEOREM | NOT_DERIVED | NO_ORIENTATION_FROM_CLUSTER[spectral subspace unoriented] |
| T6780 | FINITE_COMPUTATION | PROVEN | PROVEN[S-FRAME not rotation-covariant on 3994/3994 LCG; S-EIG-1 covariant on simple spectrum 3994] |
| T6784 | THEOREM | UNDERDETERMINED | PATH_B_TERMINAL[RANK_SUPPLIED: Ky Fan selects E given r; cluster rule is a candidate; no cross-rank currency without AD-122] |
| T6786 | EXPLICIT_USER_DECISION | CONDITIONAL | CAPACITY_DERIVED_CONDITIONAL[ratio dimensionless at D - r under AD-121 reindex; literal source reading A_(k-1)/G_k carries L^1 (flagged)] |
| T6787 | EXPLICIT_USER_DECISION | CONDITIONAL | PROVEN[pre/post: boundary index D - r - 2 = [G] exponent; ratio dimensionless (AD-121, AD-122)] |
| T6788 | FINITE_COMPUTATION | PROVEN | PROVEN[rank-one consistency: area ratio with G_(D-1) = G_D / l_a equals S85 chi' on 8946/8946] |
| T6789 | EXPLICIT_USER_DECISION | CONDITIONAL | CAPACITY_LABEL[CAPACITY_DERIVED at D - r with AD-121; post capacity needs AD-122 KK (EXTERNAL_STANDARD); no inserted area] |
| T6790 | PREMISE_SUPPLIED | CONDITIONAL | ENTROPY_PREMISE[no source quote for S-conservation; AD-124 premise; f_j symbolic] |
| T6791 | FINITE_COMPUTATION | PROVEN | PROVEN[f = 0 reproduces S91 chi' (8946/8946)] |
| T6792 | THEOREM | PROVEN | PROVEN[box theorem rho_a = 1 + x_a/(S - x_a) > 1; argmax = least extent on all boxes d = 3..6] |
| T6793 | THEOREM | PROVEN | PROVEN[ball rho_n = pi/2, 1, pi/4, 2/3, 3pi/16 (n = 2..6): sign +, 0, -, -, - => no universal sign] |
| T6794 | THEOREM | PROVEN | PROVEN[prism rho = 1 + 2 Vol(K')/(w A(dK')) > 1 (1092/1092); cylinder R = 1, w = 2: least occupancy (disc) != argmax rho (axis); no universal convex sign] |
| T6795 | DECLARED | UNDERDETERMINED | CONVENTION_DEPENDENT[c = 1: no subthreshold stage; c = 2: 966/1092 first stages subthreshold] |
| T6796 | THEOREM | PROVEN | PROVEN[relaxation: A(box) > A(ball of equal volume) certified with rational pi bounds on all boxes n = 2..6] |
| T6797 | THEOREM | PROVEN | PROVEN[direct-r box ratio = product of sequential ratios in every order (product fibre); ball telescopes only with cube fibre; relaxation breaks telescoping] |
| T6798 | FINITE_COMPUTATION | PROVEN | NO_SUBTHRESHOLD_STOP_BEFORE_ENDPOINT[boxes c = 1: 210/210 (d4); c = 2 stops: d4 142/210; balls n >= 4 stop at stage 1] |
| T6799 | THEOREM | NOT_DERIVED | NO_DIRECT_ONE_TRIGGER_LAW[cascade completes up to d - 1 stages (c = 1); m_cascade is not a direct rank (Rule 84)] |
| T6800 | DECLARED | PROVEN | PROVEN[post-fold retrigger = SEQUENTIAL with its own trigger record] |
| T6801 | FINITE_COMPUTATION | PROVEN | PROVEN[least occupancy = avalanche argmax on all boxes; cylinder witness: they differ off boxes] |
| T6802 | FINITE_COMPUTATION | PROVEN | CDT_CHANNEL[P1 transfer-matrix-64 irreducible and primitive (m = 1, 2): simple Perron-Frobenius leading eigenvalue; one temporal cut type] |
| T6803 | FINITE_COMPUTATION | PROVEN | TN_TOY[Schmidt rank chi_b^k per cut; channel count = #axes with chi > 1; no direction semantics] |
| T6804 | FINITE_COMPUTATION | BLOCKED | BLOCKED_WITH_EXACT_REASON[no independent GFT/TGFT construction in repo] |
| T6805 | THEOREM | NOT_DERIVED | NO_CHANNEL_TO_DIRECTION_MAP |
| T6806 | THEOREM | UNDERDETERMINED | NOT_COMPARABLE[Path A has no native mode count] |
| T6809 | THEOREM | UNDERDETERMINED | PATH_C_TERMINAL[RANK_UNDERDETERMINED: capacity derived conditionally (AD-121/122/124); no direct one-trigger rank law; m_cascade separate] |
| T6811 | FINITE_COMPUTATION | PROVEN | PROVEN_AND_IMPLEMENTED[9 model classes: TS89 d3/d4, TS92 d5/d6, LCG, W90 + 24 perturbations, SIMP3, SIMP4, ELL92; spatial d, D = d + 1] |
| T6812 | FINITE_COMPUTATION | PROVEN | PROVEN_AND_IMPLEMENTED[direct KF enumerator: 14910 direct records (all tie choices), d = 3..6, r = 1..d-1] |
| T6813 | FINITE_COMPUTATION | PROVEN | PROVEN_AND_IMPLEMENTED[sequential enumerator: S-FRAME (all ties), S-EIG-1, cluster; one record per trigger] |
| T6814 | FINITE_COMPUTATION | PROVEN | INTERMEDIATE_ADMISSIBILITY[c = 1: every stage admissible; c = 2: 9993 direct records whose every reachable history fails an intermediate trigger] |
| T6815 | FINITE_COMPUTATION | PROVEN | PROVEN[10 invariants equal on outcome-equivalent pairs; history-equivalent pairs 0 (r >= 2)] |
| T6816 | FINITE_COMPUTATION | PROVEN | CLASSIFIED[c = 1: all direct records OUTCOME_EQUIVALENT (d = 3..6); c = 2 d4 r2: 95 equivalent, 269 irreducible (intermediate trigger), 0 direct-inadmissible; endpoint: d3 none, d4 r = 1 only] |
| T6817 | FINITE_COMPUTATION | PROVEN | GAP_STRATA[unique direct set at a gap; at a tie the direct KF record carries the same choice set: no path dependence removed] |
| T6818 | THEOREM | PROVEN | SYMBOLIC[ordered equality strata d = 3..6: KF direct sets = S-FRAME reachable sets on all (stratum, r)] |
| T6819 | FINITE_COMPUTATION | PROVEN | SIMPLICES[S-EIG-1 = KF on simple spectrum; S-FRAME = KF on SIMP3 r1 9/2132; M and U selectors identical (w = 1)] |
| T6820 | FINITE_COMPUTATION | PROVEN | ELLIPSOIDS[rotated ELL92: S-FRAME = KF on 0/84 (state, r)] |
| T6821 | FINITE_COMPUTATION | PROVEN | GENERIC[LCG r1: S-FRAME = KF 0/3994; W90 + perturbations 0/25; finite samples only] |
| T6822 | FINITE_COMPUTATION | PROVEN | IRREDUCIBLE_WITNESSES[S-FRAME vs KF: non-zero off-diagonal block entry (23 minimal witnesses); c = 2 boxes: intermediate trigger; never N_events] |
| T6823 | FINITE_COMPUTATION | PROVEN | DISTRIBUTIONS[cluster r: boxes d4 126/56/21/7 (r = 1..4); LCG r = 1 3994/3994; m_cascade reported separately] |
| T6824 | FINITE_COMPUTATION | PROVEN | MAXIMA[cluster r_max = d (cube); endpoint-admissible cluster max d5 2, d6 3; candidate dynamics {1, n}; KF rank supplied; m_cascade max (c = 1) = d - 1, separate] |
| T6825 | THEOREM | PROVEN | PROVEN[orientation fibres: half of the r! 2^r ordered signed histories give the direct orientation] |
| T6826 | FINITE_COMPUTATION | PROVEN | PROVEN[direct and sequential residual stabilisers equal on all boxes] |
| T6827 | FINITE_COMPUTATION | PROVEN | PROVEN[six quantities per history: direct N_events 1, n_geom r; sequential N_events r, n_retrig r - 1; n_enc, n_large, n_peaks open] |
| T6829 | THEOREM | PROVEN | SYMBOLIC_PROOFS[box ratio, telescoping, KF = S-FRAME on strata, gap uniqueness] |
| T6830 | FINITE_COMPUTATION | PROVEN | FINITE_ONLY_FLAGS[6/6 finite claims labelled] |
| T6831 | THEOREM | NOT_DERIVED | NO_RANK_INFERENCE[tensor-network channels lack a direction map] |
| T6834 | FINITE_COMPUTATION | UNDERDETERMINED | PATH_D_TERMINAL[c = 1 boxes: every direct record outcome-equivalent to an admissible sequential history; irreducibility only via convention c = 2 or a frame-dependent selector; rank distributions candidate-only => RANK_UNDERDETERMINED] |
| T6836 | EXPLICIT_USER_DECISION | CONDITIONAL | UPDATE_CONDITIONAL[AD-113 rank-r; AFFINE_MAP + WEAK_STAR_CONTINUOUS + DIRAC_COMPATIBLE visible] |
| T6837 | FINITE_COMPUTATION | PROVEN | PROVEN[twisted group (order 1920) isomorphic to W(D5) via g -> g (-I)^par(pi) (3686400 pairs); not the standard subset (meet 960); COMPARATOR PARTIAL] |
| T6838 | FINITE_COMPUTATION | PROVEN | PROVEN_AND_IMPLEMENTED[81 second-neighbourhood stars from L_x cap L_z; Rule 63 equivariance 8/8] |
| T6839 | FINITE_COMPUTATION | UNDERDETERMINED | FRAME_SCOPED[second neighbourhood frames 2/81 (S91 first star 2); complex-wide 2; new frames among the 79: 0] |
| T6840 | PREMISE_SUPPLIED | CONDITIONAL | MATCHING_SUPPLIED[equivariant axis matching possible at 0/81 vertices; no invented matching] |
| T6841 | THEOREM | NOT_DERIVED | NO_NATIVE_MAP[E_coll -> Q: L_x cap sigma L_x = 0 at 81/81 vertices; complexification lands in T_spatial tensor C, not L_x; no native R^n -> L_x] |
| T6842 | THEOREM | PATH_DEPENDENT_OR_NO_GO | CLASS_C_COMPARATOR[extra structure only; STRICT TRANSPORT/FIELD NO_GO scoped (AD-116)] |
| T6843 | PREMISE_SUPPLIED | NOT_DERIVED | NOT_DERIVED[U(3) x U(2) links extra structure; S91 scope kept] |
| T6844 | FINITE_COMPUTATION | PATH_DEPENDENT_OR_NO_GO | NO_NATIVE_DOUBLE_COVER[4 candidates: Segre scalar T_yx T_xy = s id on 129/129 edges, positive rational on 26 only under the c = 1 representative (T unique up to C*: sign not native); det line connected; bipartite and star-ordering covers not native] |
| T6845 | FINITE_COMPUTATION | PATH_DEPENDENT_OR_NO_GO | MONODROMY_OBSTRUCTED[Z2] (94/94 triangles; no native cover) |
| T6846 | DECLARED | PROVEN | RETIRED[81/73 not used by any active status] |
| T6847 | THEOREM | UNDERDETERMINED | FAMILY_UNDERDETERMINED[no native multiplicity theorem; BWB/Kodaira MODULO AD-83] |
| T6851 | THEOREM | PROVEN | RECORDED[Lambda(5) constant product; nonconstant family needs a native twist and a varying base] |
| T6852 | FINITE_COMPUTATION | UNDERDETERMINED | H_UNIQUE_CANDIDATE[(1,1,1,2): cluster r = 3 removes order dependence but is endpoint-inadmissible in d = 4; extent strata = U eigenstrata on boxes only] |
| T6853 | PREMISE_SUPPLIED | CONDITIONAL | CASCADE_CONDITIONAL[rank-one premise (AD-120) \| cluster candidate r = 3 at (1,1,1,2) inadmissible \| Path C sequential: no stop on boxes (c = 1); m_cascade not merged] |
| T6856 | THEOREM | UNDERDETERMINED | AGREE[no path yields a native one-trigger rank law: A no stability operator; B rank supplied; C no direct law; D outcome-equivalent on boxes] |
| T6857 | THEOREM | UNDERDETERMINED | RANK_UNDERDETERMINED[no native one-trigger rank law: no stability operator (A), rank supplied (B), no direct law (C)] |
| T6858 | EXTERNAL_COMPARATOR | NOT_DERIVED | COMPARATOR_v2.4[holonomy partial (twisted W(D5)); gauge group, orientation, family, non-abelian residual NOT_DERIVED] |
| T6859 | THEOREM | UNDERDETERMINED | SST92_STRICT[EVENT_RANK=2, UPDATE=1, SELECTION_CASCADE=2, ORIENTATION=2, TRANSPORT_FIELD=2, FAMILY=2] => SM_STRUCT_CONDITIONAL_GRAPH_ONLY[P*] |
| T6860 | EXPLICIT_USER_DECISION | UNDERDETERMINED | SST92_SPLIT_ALL[EVENT_RANK=2, UPDATE=1, SELECTION_CASCADE=2, ORIENTATION=2, TRANSPORT_FIELD=2, FAMILY=2] => SM_STRUCT_CONDITIONAL_GRAPH_ONLY[P*] (AD-85 pending; separate) |
| T6861 | FINITE_COMPUTATION | PROVEN | GATE_V27[6/6 synthetic cases; 3 negative controls rejected] |
| T6862 | FINITE_COMPUTATION | PROVEN | DIAGRAM_FROM_T_VERDICTS[9 arrows; worst class over sources] |
| T6863 | FINITE_COMPUTATION | PROVEN | STAR_DISCIPLINE[106/106 star tasks of Blocks B-H with computed verdicts (B-G 98 + H 8); violations 0] |
