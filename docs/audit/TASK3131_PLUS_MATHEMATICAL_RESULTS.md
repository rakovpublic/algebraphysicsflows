# Session 71 mathematical results (T3131–T3300)

Statuses from the closed enum; row codes refer to the certificate rows of the registered operations (they are identifiers, not task numbers).

## PROVEN_COMPUTER_ASSISTED

- **T3143** (P1; -): Exact Collatz-Wielandt certificates (A_m symmetric, nonnegative, connected support): u*(6) in [1966897/1000000, 983449/500000] (s=174), u*(7) in [2214533/1000000, 1107267/500000] (s=969); both S70 NUMERICAL values lie inside; u_m = (11/10) q passes the PD test.
- **T3146** (SHARED; S1): Chain as typed operations: dim k = 46, so(10) = 45; for the tripotent e1: vector stabiliser V1 = 25, line stabiliser L1 = 26, S69 g' = L1 cap so(10) = 25 (flag 1), V1 cap g' = 24, V1 != g' (same su(5), different centre).
- **T3148** (SHARED; S1): g'' at root level: dim 12, derived 11 = su(3)+su(2), roots type A2+A1 (8 roots). Native characterisation: g'' = Stab_so(10)(vector e1) cap Stab_so(10)(line e2) (row 3150 code 2), equivalently L2 cap so(10) cut by the single trace condition tr(P_1/2(e1) A) = 0. The stabiliser of the colinear 6-dim sector in L1 cap so(10) is 13-dim (one u(1) larger than g'').
- **T3151** (SHARED; S1): Albert orbits by rank under inn(Albert) (79-dim compact E6 x U(1), skew-hermitian): stabiliser dims at E00 (rank 1) vector 46 / line 47, real orbit tangent 33; generic diag(3,2,1) vector 28. Complex parabolic of E00 in inn_C: line 63, vector 62, nilradical 16, Levi 47: the projective rank-1 orbit has complex dimension 16 (Cayley plane).
- **T3152** (SHARED; S1): Michel step 1: the rank-1 orbit through E00 is isolated in its stratum (Michel certificate flag 1); the generic diag(3,2,1) orbit is not. On real h3(O): E00^# = 0, so E00 is stationary for N on the unit sphere; Hessian inertia (1, 9, 16), 16 null directions = the F4 orbit (degenerate, Morse-Bott type).
- **T3153** (SHARED; S1): K0 orbit of the tripotent e1 in W: complex parabolic in k_C has line stabiliser 36, vector stabiliser 35, nilradical 10, Levi 26; projective orbit dimension 10.
- **T3154** (SHARED; S1): Michel step 2: the e1 orbit (isotropy u(5)-type) is isolated in its K0 stratum (Michel flag 1): MICHEL_CRITICAL. Michel criticality is recorded separately and does not select.
- **T3155** (SHARED; S1): X14 orbit structure for the second tripotent: competitor 1 (colinear e2) gives V(e1) cap L(e2) cap so(10) of dim 12, centre 1, derived 11, rank 4 (= g''); competitor 2 (orthogonal f) gives dim 16, centre 1, derived 15, rank 4 (u(4)-type). Two inequivalent orbit types.
- **T3161** (SHARED; S1, S2, S3, S4, S5, S7, S8, S9, S11): Orbit-invariance certificate: the slot swap is a native triple automorphism mapping e1 <-> e2 and conjugating the stabiliser data, so structural invariants computed at one point of an orbit type hold on the whole orbit (section 0.9). It does not relate the two orbit types.
- **T3162** (P7; S1): P7 selector on the [3,2] strip (6 vertices, 14 edges, |Aut| = 16, all foliation-preserving): beta = -1: 729 assignments, minimum -14, 3 minimisers forming one orbit (ORBIT_INVARIANT); beta = +1: minimum 2, 108 minimisers in 3 orbits under S3 x Aut (18 under S3 alone): not selected.
- **T3163** (P8; S1): P8 BD minimiser orbits under S3 x Aut(poset): chain4 6 minimisers / 1 orbit; diamond 12 / 2 orbits (min -1/2); antichain3 27 / 3 orbits; chain5 6 / 1 orbit; 2+2 36 / 5 orbits.
- **T3164** (P9; S1): F4 on minimal idempotents: dim f4 = 52, stabiliser of E00 = 36 (spin(9)), orbit dimension 16 = dim OP^2; a compact-group orbit is closed and an orbit of full dimension in the connected manifold OP^2 is open, hence F4 is transitive. Frame stabiliser 28 (so(8)).
- **T3167** (SHARED; S1): Rank-1 points are stationary points of N on the unit sphere of real h3(O) (E00 and, by F4-equivariance, its orbit); they are saddle-type (inertia 1 positive, 9 negative, 16 null along the orbit), not minima.
- **T3168** (SHARED; S1): The e1 orbit is the pure-spinor cone: its projective orbit has dimension 10 = dim of the pure-spinor variety of Spin(10), with Levi 26 of the line-stabiliser parabolic.
- **T3171** (SHARED; S4, S9): Electric charge on W from the unbroken generator: 3Q eigenvalues -3:1, -2:3, -1:3, 0:2, 1:3, 2:3, 3:1 (16 states); integral/fractional pattern matches colour triality.
- **T3176** (SHARED; S7): Antilinear intertwiners J = M conj on A0: complex dimension 4 for g'', 1 for so(10), 0 for k.
- **T3177** (SHARED; S7): No so(10)+u(1)-compatible real structure (the u(1) charge obstructs: 0 intertwiners for k); the so(10) one J0 = M0 conj is unique up to phase with J0^2 = +1 (c a positive rational square).
- **T3178** (SHARED; S7): Real forms re-audited: str0(h3(O)) has trace-form inertia (26, 52, 0) (E6(-26)), the FTS algebra (54, 79, 0) (E7(-25)); neither is compact.
- **T3182** (SHARED; S7): X15 verdict: ORBIT_INVARIANT with resolution NATIVE_RESOLUTION: the so(10)-compatible J0 is unique up to phase (U(1) orbit), J0^2 = +1, and maps the 6Y = -3 doublet onto the 6Y = +3 doublet: exactly one complex doublet H with H~ = J0 H. Adoption of X15 stays NONE.
- **T3183** (SHARED; S7, S8): One complex H = (1,2)_{1/2} supplies H and H~ through J0 (J0 maps each 6Y eigenspace of A0 onto the -6Y eigenspace).
- **T3184** (SHARED; S7): Colour-singlet part of A0 is 4-dim, closed under the Jordan product and the hermitian triple, contains E00 and E11, has two Y-eigenvalues and equals h2(C)_C (audit D11).
- **T3186** (SHARED; S9): Higgs-vacuum orbit: stabiliser of h in D+ is 9-dim (derived 8 + centre 1 = su(3)+u(1)_em); g'' is transitive on the real 3-sphere of D+: one orbit.
- **T3188** (SHARED; S9): Because g'' is transitive on the doublet sphere, every nonzero doublet direction is Michel-critical; existence of a nonzero vacuum still needs a potential (ewsb_vacuum71 OPEN).
- **T3189** (SHARED; S8): 9 g''-invariant symmetric trilinears W x W x A0, 9 blocks each of multiplicity 1, all B-L neutral: 4 doublet-type (Yukawa) and 5 triplet-type.
- **T3190** (SHARED; S8, S11): Triplet couplings Q Q T-type and Q L Tbar-type are both present: triplet exchange is not forbidden by the native symmetries.
- **T3192** (SHARED; S4): Native B-L: the centraliser of g'' in so(10) is 2-dim; the unique direction vanishing on the A0 doublets has primitive charges (3, 1, 1, -1, -3, -3) on (L, d^c, u^c, Q, e^c, nu^c) (S69 orientation), and Y - a(B-L) vanishes on both W doublet sectors.
- **T3195** (SHARED; S11, S9): Goldstone accounting: 21 (k -> g'), 13 (g' -> g''), 3 (g'' -> su(3)+u(1)_em).
- **T3196** (SHARED; S8, S11): nu^c nu^c: Sym^2(W) has 1 g''-invariant, supported on the neutral singlet, and 0 so(10)- or k-invariants: a Majorana term is allowed only after breaking to g''.
- **T3217** (SHARED; S6, S11): Mirror accounting on the e7 route: the conjugate 27bar is forced (vector-like 56).
- **T3256** (P7; S1): Selector with full symmetry: beta = -1 one orbit (ORBIT_INVARIANT, not selected); [3,3] at beta = +1: 6 minimisers, one orbit, each using all three idempotents (no single idempotent chosen).
- **T3259** (P7; S1, S2, S3, S4, S5, S6, S7, S8, S9): MAP.CDT_dynamics check: no X1a/X3/X4 tag reaches any STRUCT node (all paths, all-extensions state).
- **T3269** (P8; S1): BD orbit analysis extended to chain5 (6 minimisers, 1 orbit) and 2+2 (36, 5 orbits).
- **T3276** (P9; S1): Der(O) = g2 (14); stabiliser of e1 is 8-dim semisimple of rank 2 (su(3)), orbit tangent 6 = dim S^6, so G2 is transitive on S^6 (closed + open orbit); the g2-stabiliser acting on both bi-Cayley slots lies in and spans the colour su(3) of g'' (dim 8).
- **T3277** (P9; S1): X13 within-orbit: P9.L0.embedding71 ORBIT_INVARIANT (all choices of unit related by G2); choosing the unit is not native selection.

## PROVEN_AND_IMPLEMENTED

- **T3135** (ALL; S1, S2, S3, S4, S5, S6, S7, S8, S9, S10, S11): STRUCT gate S1-S11 implemented as a registered Java operation (statuses NATIVE / ORBIT_INVARIANT / CONDITIONAL_ON[...] / NO_GO[...] / OPEN; outcomes STRUCTURAL_SM_DERIVED / _CONDITIONAL / BLOCKED) for all nine paths.
- **T3136** (ALL; -): Nine-path typed graph moved into Java (Session71TypedGraph): S68 base (203 nodes) + S70 nodes ported (119, statuses/deps/kind/own/adoption/regime/path identical to the S70 JSON: 0 differences) + 171 S71 nodes = 493 nodes, 739 edges, 0 violations; Python re-propagation kept as independent check.
- **T3137** (ALL; -): Section 0.9 orbit checker: finite carrier, explicit generators, assignments; returns |G|, #orbits, closure and single-orbit flags, orbit sizes (generic; used for P7/P8 selector sets).
- **T3138** (ALL; -): Extension register v6: X14 (U(5)->SM orbit-type selection), X15 (Peirce-0 real structure, resolution NATIVE_RESOLUTION), X16.P1/P7/P8/P9 (families), X17 (independent link variables) added with adoption NONE; X11 keeps resolution NATIVE_RESOLUTION outside adoption; X1a/X3 PROVISIONAL, X4 ADOPTED unchanged.
- **T3139** (SHARED; S1, S2, S3, S4, S5, S7, S8): Session 70 SHARED results re-expressed as STRUCT evidence nodes (S1 g'' 8+3+1, S2 Z6 on W, S3 chirality, S4 primitive 6Y lattice, S5 anomaly traces, S7 doublet, S8 Yukawa) entering paths only through MAP.SHARED->Pk.
- **T3140** (ALL; S1, S2, S3, S4, S5, S6, S7, S8, S9, S10, S11): Starting STRUCT table per active path written (struct_table in the typed-graph JSON, author and all-extensions states).
- **T3141** (P1; -): P1 stack profiled in the single budgeted tool run (outside surefire): 7 entries, total 104.5 s, peak sampled heap 1249 MB (productTriple67 72.95 s / 1233 MB). The earlier 'stack exceeds test budget' cause is a surefire-time problem, not a memory wall at T=3, m=1.
- **T3145** (ALL; -): Author Decision Packet v4 written (X14, X15, X16, X17 and every NONE extension: native attempt, evidence, recommended decision); adoption states unchanged.
- **T3165** (ALL; S1): Spontaneous-choice typing recorded separately: shared chain MICHEL_CRITICAL yes, ORBIT_INVARIANT yes, NATIVELY_SELECTED no; P7 orbit-invariant (beta = -1), P8 none, P9 orbit-invariant; none selected.
- **T3174** (SHARED; S1, S2, S4, S11): STRUCT S1, S2, S4, S11 evidence and the selection_chain71 condition updated on every SHARED STRUCT node.
- **T3198** (SHARED; S7, S8, S9): STRUCT S7 (orbit-invariant real structure; cone still needs the selection chain), S8 (conditional on the chain), S9 (OPEN: vacuum existence) assigned with witnesses.
- **T3199** (ALL; S7): Coincidence nodes P1 (four doublets in Omega^1; H1) vs EJP (one complex doublet): no evidential transfer, no proved map.
- **T3201** (ALL; S6): Family criteria fixed (three g''-isomorphic independent chiral W copies, no mirrors, anomaly-free, native multiplicity space commuting with the gauge algebra).
- **T3220** (ALL; S6): Literature anchors recorded as labels only (Dubois-Violette-Todorov, Boyle, Furey-Hughes, Manogue-Dray-Wilson).
- **T3223** (ALL; S6, S11): STRUCT S6 evidence per path and exotic entries for S11 written (families_e7 NO_GO_SCOPED).
- **T3224** (ALL; S6): Family nodes per path, e7/Freudenthal SHARED nodes, MAP requirements and mirror states added to the typed graph.
- **T3248** (ALL; -): P1-EJP coincidence nodes: no proved map; representation-level resemblance only.
- **T3249** (P1; -): P1 nodes and packet entries for X5, X6, X7a, X7b, H1, X16.P1 updated; adoption unchanged.
- **T3264** (P7; -): P7 rows and packet entries (X10.P7, X12.P7, X15, X16.P7, X17) updated; adoption unchanged.
- **T3286** (ALL; S1, S2, S3, S4, S5, S6, S7, S8, S9, S10, S11): STRUCT gate evaluated: every path BLOCKED in the author state and in the all-extensions counterfactual (S9 OPEN everywhere; S11 NO_GO_SCOPED on P7-P9, OPEN on P1); frozen P2-P6 carried from their N-gates without upgrade.
- **T3287** (ALL; -): 54 N-gates unchanged in method: author 0 derived / 0 conditional / 54 fail; all-extensions 0 / 18 / 36. STRUCT never promotes N-gates.
- **T3288** (ALL; -): Minimum STRUCT repair sets per path computed from the graph (blocking components, their minimal blockers and the extension tags of the all-extensions state).
- **T3289** (ALL; -): Typed graph regenerated from the Java operation (JSON + schema + .md), nine PATH_STATUS appends and the proof-dependency JSON written.
- **T3290** (ALL; -): Register v6 and Decision Packet v4 finalised; adoption states unchanged; resolution kept separate from adoption.
- **T3291** (ALL; -): Structural SM report written.
- **T3292** (ALL; -): Mathematical results, gap register and scenario matrix written.
- **T3293** (ALL; -): Task records (170, closed enum, path, STRUCT tags), blocker register and falsifications written.

## PARTIALLY_PROVEN

- **T3142** (P1; -): Content-addressed cache (SHA-256 manifest) for 6 of 7 stack results. combinedCarrier63 FAILED in the official run: the stack entry passed [5] instead of [face, alpha] (MathFailure 'Supply [face, alpha]'); entry fixed in source to [5, 3/4] after the run, not re-run (budget).
- **T3147** (SHARED; S1): g' = u(5) at root level: derived 24 for both V1 and g', centres 1, rank 5; roots of g' = 20 of the 40 roots of k, type A4 (row 3151). The Peirce 1/10/5 decomposition was not separately recomputed in S71 (S70 counts stand).
- **T3159** (SHARED; S1): Native stabiliser lattice {vector,line}(e1) x {vector,line}(e2): in so(10) dims 11, 12 (= g''), 12 (flipped), 13; in k dims 12, 13, 13, 14; plus the 16-dim u(4)-type orthogonal branch. Not an enumeration of every maximal-rank isotropy subalgebra.
- **T3160** (SHARED; S1): The orthogonal-tripotent branch (derived su(4)-type, dim 15, centre 1) is also Michel-critical and competes with the SM branch; the full so(6)+so(4) Pati-Salam branch was not computed.
- **T3166** (SHARED; S1): Lowest invariants used: trace, cubic norm N on the Albert space (stationarity at E00), the pure-spinor quartic F on W evaluated at the tripotent points (1/6, 1/12). The full ring of low-degree invariants was not enumerated.
- **T3172** (SHARED; S11): Broken-generator counts along k -> g' -> g'' -> H: 21, 13, 3 (exact). Their g'' quantum numbers were not tabulated.
- **T3187** (SHARED; S4, S9): Q computed on all of W (row 3172); A0 component charges were not tabulated separately.
- **T3194** (SHARED; S11): Scalar inventory of A0: 6Y = -3 (2), -2 (3), 2 (3), 3 (2) = H, Tbar, T, H~ (complex dims); selector fields per path listed in the graph. Fates of the colour triplets OPEN.
- **T3202** (SHARED; S6): Freudenthal triple on C+J+J+C (dim 56): omega nondegenerate antisymmetric; 54 generators generate a 133-dim Lie algebra, omega-invariant over the full basis (0 defects, exact). Quartic q = (ab - T(A,B))^2 + 4aN(A) + 4bN(B) - 4T(A#,B#) is invariant at 4 exact sample points x 133 generators (532 checks, 0 defects) - sampled, not a symbolic identity; verifier adds Krutelevich group checks.
- **T3208** (SHARED; S6): Frame stabiliser so(8) (dim 28) computed; the 3 + 8v + 8s + 8c decomposition and the W restriction were not.
- **T3246** (P1; -): Python checks the P1 cache hashes and the u* certificate arithmetic; route (b) and relaxed-fluctuation checks impossible (T3226/T3228).
- **T3266** (P8; S10): Path-ordered vertex-built transport along chains is path-independent on the diamond (0 of 1 chain pairs differ; independent links 1 of 1); the covariant finite-difference operator was not built.

## CONDITIONAL

- **T3235** (P1; S1, S2): P1 S1/S2: CONDITIONAL_ON[X7a, X7b] in the all-extensions state (hypercharge ray not native).
- **T3236** (P1; S3, S5): P1 S3/S5: CONDITIONAL_ON[X5, X6, X7a, X7b].
- **T3237** (P1; S4): P1 S4: CONDITIONAL_ON[X7a, X7b].
- **T3238** (P1; S8): P1 S8: CONDITIONAL_ON[H1, X6, Y1] plus the S1/S2 tags.
- **T3254** (P7; S1, S3): W-valued vertex sections: sector table via MAP.SHARED->P7, conditional on the chain (X10.P7, X14).
- **T3255** (P7; S7): A0-valued vertex sections with J0 (X15 resolved natively up to phase), conditional on the chain.
- **T3268** (P8; S1, S3, S7): Element sections conditional on the chain (X10.P8, X14).
- **T3280** (P9; S1, S7): CFS matter/Higgs via MAP.SHARED->P9, conditional on the chain.

## NO_GO

- **T3156** (SHARED, UNDERDETERMINED; S1, S2, S4): Michel step 3: both e1 and e1+f are tripotents, stationary for every V = a|x|^2 + b|x|^4 + c F, and both Michel-isolated; F/|x|^4 = 1/6 at e1 and 1/12 at e1+f, so which type minimises depends on the sign of the undetermined coefficient c. Scope: native quartic potentials on W.
- **T3158** (SHARED, UNDERDETERMINED; S1, S2, S3, S4, S5, S7): X14 verdict: within one orbit type the chain is ORBIT_INVARIANT (slot-swap automorphism, row 3150); selection between orbit types (colinear vs orthogonal second tripotent) is not native: NO_GO[UNDERDETERMINED], giving CONDITIONAL_ON[X14] in the all-extensions state. Not NATIVELY_SELECTED.
- **T3181** (SHARED, NO_GO_SCOPED; S7): 64 native compositions (kappa with the E00/E11 swap, octonion sign automorphisms, the Peirce reflection of E00, the phase i): 0 are g''-, so(10)- or k-compatible real structures; kappa itself is not g''-compatible (the kappa-commuting part of g'' is 9-dim). Scope: these 64 compositions.
- **T3193** (SHARED, NO_GO_SCOPED; S11): Proton protection: QQQL has 2 g''-invariants with B-L sum 0, and the triplet pair QQT/QLTbar is allowed; no native symmetry forbids B-violation. Scope: g'' and B-L at trilinear and QQQL level.
- **T3205** (SHARED, NO_GO_SCOPED; S6, S11): e7/Freudenthal family route: the 56 restricted to g0 = e6 + C has weights -3, -1, 1, 3 of dims 1, 27, 27, 1 and T(A,B) pairs the two 27s g0-invariantly: vector-like (27 + 27bar + 1 + 1), mirrors forced. Scope: the 56 of e7 under its 3-grading.
- **T3230** (P1, NO_GO_SCOPED; S10): P1 S10 in author state: product fluctuations give no local gauge fields (S68 local_gauge_fields, localGauge68 [1,4] recomputed and cached in the S71 stack run); alternatives relaxed71 / twisted71 OPEN, link variables CONDITIONAL_ON[X17]. Scope: S67/S68 product triple fluctuations.
- **T3251** (P7, NO_GO_SCOPED; S10): Vertex-built links g_vw = U(x_w)U(x_v)^-1: 0 of 8 triangles of the [3,2] strip carry holonomy (pure gauge); independent links: 8 of 8. A native link field from vertex data is flat; a dynamical connection needs independent link variables (X17). Scope: vertex-built Str-valued links.
- **T3267** (P8, NO_GO_SCOPED; S10): Order-induced (vertex-built) link fields are pure gauge; local gauge fields need independent links (X17). Scope: vertex-built links on causal-set chains.
- **T3279** (P9, NO_GO_SCOPED; S10): A pointwise frame automorphism changes 3 of 6 ordered frame-pair T-values: the S70 CFS action has only a global symmetry, no local gauge invariance. Scope: the S70 frame CFS action.

## Literature anchors (labels only, never proof)

Dubois-Violette–Todorov; Boyle; Furey–Hughes; Manogue–Dray–Wilson (three-generation proposals); Distler–Garibaldi (E8 obstruction); Krutelevich (Freudenthal triple transformations, used only as the verifier's independent check).
