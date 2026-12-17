# Session 77 selection spine (P7)

Chain: definitions → equivalences → native sources → orbit-type selection → one-line criterion → remaining premises → composite connection → carriers / S11-ALG → families → one-family content.

## 1. Definitions and equivalences

- **T4166. Prove or refute the axiom reduction X22 ∧ X23b ↔ A1 on the repository objects.** — PROVEN_COMPUTER_ASSISTED: THEOREM: for the X23a affine (Whitney) interpolant with pure vertex values, q(sum t_i x_i) = sum_{i<j} 2 t_i t_j q(x_i, x_j); hence A1 (all-face cone-valuedness) <=> every edge pencil pure (X23b as edge cone-valuedness) <=> X22 + B-admissibility. Checked on simplices k = 1..5 (120 checks each, 0 failures); converse: quadratic forms fixed by barycentric values (rank (k+1)(k+2)/2); 969 test triples: all-edge-pure 228 = face-pure 228; X22 alone does not imply A1 (588 X22-only triples). Equivalence is a theorem edge, not an adoption (AD-12 NO).
- **T4167. Jordan-theoretic characterisation of the selection datum.** — PROVEN_COMPUTER_ASSISTED: (i) pure cone = minimal tripotents up to scale (44/44; Peirce dims of e1 (1, 10, 5)); (ii) colinear (cap 3) <=> P0(x)y = 0 <=> q(x, y) = 0 (166/166), while Jordan collinearity is strictly stronger (= cap 3 and h-orthogonal, 135 of 166); (iii) orthogonal => cap 1 (56/56), cap 1 strictly larger (110).
- **T4168. Equivalent characterisations of the point + line stabiliser.** — PARTIALLY_PROVEN: (a) PROVEN: Stab_so10(point + line) = su(5)_J cap Stab(V6) = 12 (u5 version 13 = Stab_k([e1], line)); k versions 25 / 26 / 22 / 13. (c) PROVEN: F4 = Der(Albert) 52, Stab(E22) = spin(9) 36. (b) BLOCKED_WITH_EXACT_REASON: the octonionic-unit form needs a complex unit of O inside the repository Albert model; no native object supplies it.
- **T4176. Complete the subtriple correspondence (T4085 carried).** — PROVEN_COMPUTER_ASSISTED: Subtriple <-> line correspondence on the pure pool: 276 pairs, 166 colinear, each colinear span a totally pure Jordan subtriple (166/166); orthogonal spans (56) are never totally pure; pair -> line injective modulo scaling onto the 150 colinear lines. Domain: non-proportional pure pairs.
- **T4182. Jordan definability of the selected line.** — PROVEN_COMPUTER_ASSISTED: The line through e1, e2 has three agreeing definitions: Jordan subtriple span (dim 2), V2(e1) + V2(e2), Clifford annihilator of N = L1 cap L2 (dim N 3). All need e1, e2 selected first.
- **T4184. Hard-core reduction and Whitney compatibility.** — PROVEN_COMPUTER_ASSISTED: Hard-core reduction is compatible with X23a: 171 centre-admissible triangles, all cone-valued at test points; on admissible triangles the one-step reduction is exactly A1 (328 face points, all qRank 1).

## 2. Native sources

- **T4169. Native-source inventory for each characterising datum.** — NO_GO[NO_GO_SCOPED]: Native-source inventory: six existing objects (k-invariants, Albert frame E00+E11, E00, Kaehler-Dirac, CDT, real structure c) have stabilisers 46, 28, 29, 46, 46, 45 and supply none of e1, collinear partner, J, sigma, l, p; commutant of so10 on W and A0 is C. Scope: the listed repository objects.
- **T4170. The CDT 3+1 / internal splitting candidate.** — NO_GO[NO_GO_SCOPED]: No MAP.CDT_dynamics->P7.internal exists; k-invariant vectors in W and A0 are 0, so an internal datum from CDT data without such a map cannot split 10 = 4 + 6 or fix J. Needed: an equivariant identification of a CDT tangent frame with internal directions (not added).
- **T4174. X10-SEL: the frame idempotent E22.** — NO_GO[NO_GO_SCOPED]: X10-SEL: f4 52, str 79; Stab_f4(E22) = Stab_f4(E00) = Stab_f4(E11) = 36; f4-orbit of E22 dim 16, Stab_str(E22) 62; no native object fixes E22. E22 definable (primitive idempotent) but not natively selected: X10 stays a representative convention.

## 3. Orbit-type selection and the one-line condition

- **T4171. One-line condition from the CCDR hard core (A3).** — NO_GO[NO_GO_SCOPED]: PR-LINE-1 outcome (ii): with the native qRank filtration, interior hard-core stars (degree 6) admit 13303161 labellings: 0 lines 1, 1 line 7280, 2 lines 434760, >= 3 lines 12861120; boundary stars 76041 (75240 with >= 2 lines); stable on [3,3], [4,3], [4,4], [5,4]; max 6 lines. The hard core implies admissibility but not one line per star: A3 has no native source. Finding: Session 75 node x14_content75 used one line per star implicitly; Session 77 makes A3 explicit.
- **T4172. Principal / minimal isotropy and Michel criticality of star types.** — PROVEN_COMPUTER_ASSISTED: Isotropy stratification of admissible stars: 34 weight classes; constant Stab 24/25 (so10 / k), one-line 12/13, two-line transverse 8/9, cone-plane 6/7, minimum 4/5. Criterion (X) (maximal non-constant isotropy) selects the one-line class uniquely; criterion (P) (principal) does not.
- **T4173. Neher-grid structure of the selection.** — NO_GO[NO_GO_SCOPED]: Neher grids on the 16 weight lines (collinear degree 10, orthogonal degree 5): 16 five-cliques and 40 four-cliques; 80 collinear and 40 orthogonal pairs. Stab_k: collinear pair 14, orthogonal pair 18, 5-clique 26, 4-clique 20; collinear and orthogonal pairs are both minimal grids, so grids do not single out (E22, e1, e2).
- **T4180. ORBIT_INVARIANT criterion (ii): equivariant invariants of the decorated-star orbit.** — PROVEN_COMPUTER_ASSISTED: k-equivariance along the decorated-star orbit: U = rot(0,1) maps Peirce projectors of e1 to those of e2, conjugates Stab_k(p1) to Stab_k(p2); content, charges and Yukawa blocks are transported equivariantly; the stabiliser dimension separates the one-line orbit from the other 33 classes.
- **T4181. ORBIT_INVARIANT test for P7 S1.** — NO_GO[NO_GO_SCOPED]: ORBIT_INVARIANT: (i) single orbit PASS; (ii) T4180 PASS; (iii) native orbit-type selection FAIL. MICHEL_CRITICAL: all five tested orbit types (H dims 26 / 14 / 13 / 8 / 10, T^H = 0) are critical, so criticality does not select one line; NATIVELY_SELECTED: no.
- **T4183. Other star types as falsifiers.** — PROVEN_COMPUTER_ASSISTED: Other star types as falsifiers: only the one-line class has Stab_k 13 (unique non-constant maximiser); constant 25, two-line 9, cone-plane 7, minimum 5 give no g'' and no SM content; criterion (P) favours the minimal (non-SM) classes.

## 4. Remaining premises

- **T4175. P7 S1/S2 status after the spine.** — CONDITIONAL CONDITIONAL_ON[A1 or (X22, X23b), X23a (AUTHOR_DEFINITION), A3, X10]: P7 S1 / S2 after the spine: remaining premises {A1 or (X22, X23b), X23a, A3, X10}; none promoted (T4169-T4174 give no native source; equivalences never promote). AD-12 = YES would replace (X22, X23b) by A1 only. The S11-ALG branch depends downstream on these selection data (P_D built from g'').
- **T4288. P7 minimum premise set.** — PROVEN_COMPUTER_ASSISTED: Minimal non-native premise set: A1 or (X22, X23b), X23a, A3, X10, X17-min, X25, fermionic MAP, X16.P7 (target-shaped, excluded from D1).

## 5. Composite connection (S10)

- **T4196. Reductive / symmetric structure of the decorated-star orbit.** — PROVEN_COMPUTER_ASSISTED: k = h + m, h = Stab_k(p) 13, m 33 (Ad(h)-invariant); complement depends on the invariant form and Hom_h(m, h) = 2 (no unique complement); (k, h) not symmetric, (k, u5), (u5, h) symmetric; [m, m]_h rank 13.
- **T4197. Canonical transporters between decorated stars.** — NO_GO[NO_GO_SCOPED]: No native edge path: the S76 transporter maps e1 to e2 but has a non-zero h-component (not a transvection); the complex has no native map into K/G'' with edge paths, so transporters are defined only up to Stab(p_i) and a path choice.
- **T4199. Holonomy and curvature of the composite connection.** — PARTIALLY_PROVEN: Homogeneous-space curvature rank 13 (non-zero). Graph holonomy BLOCKED (needs a path choice); vertex-section links have trivial plaquette holonomy (pure gauge, as S71 T3251).
- **T4200. AD-8 verdict for the composite connection.** — CONDITIONAL CONDITIONAL_ON[X17-min]: AD-8 verdict: S10 not NATIVE (no derivation_mode=COMPOSITE): missing native map into K/G'', edge paths, configuration-derived sections, pullback holonomy.

## 6. Carriers and S11-ALG

- **T4221. Classify native composite bosonic A0-valued carriers.** — PROVEN_COMPUTER_ASSISTED: Composite classification (q-values are covectors on A0, dual action): q(e1, W) dim 5 = doublet + triplet (6Y -3, -3, 2, 2, 2); q(l, W) 7 (doublets + triplet); N = q(e1,W) cap q(e2,W) 3 (triplet only); edge composites on one-line A1 configurations 0; cone- and orbit-tangent fluctuation composites 3 (triplet only); multi-line composites 5; all g''-invariant.
- **T4224. X25 verdict.** — NO_GO[NO_GO_SCOPED]: X25 verdict: no native bosonic A0 carrier (no native configuration space with doublet support). X25 stays NONE.
- **T4225. S11-ALG evaluation under AD-11.** — CONDITIONAL CONDITIONAL_ON[X25]: S11-ALG: commutant of g'' on A0 = 4; P_D = (36 Y^2 - 4)/5 is idempotent, g''-equivariant, rank 4, the unique equivariant idempotent onto the doublet pair: native on A0, applicable to a carrier only if X25 holds.
- **T4226. Algebraic symmetry / kernel inventory for deferred scenario A (S11-DYN).** — BLOCKED_WITH_EXACT_REASON: S11-DYN inventory: ALGEBRAIC_PROTECTION_CANDIDATE (P_D) but NO_NATIVE_PROTECTION (no symmetry forces a doublet kernel). Exact blocker: mass ordering / dynamics frozen by AD-13; deferred to S11-DYN.

## 7. Families and one family

- **T4246. Index route on native selection moduli.** — NO_GO[NO_GO_SCOPED]: Index route: chi(OG(5,10)) 16, H^0(O(1)) = W* (one copy, multiplicity 1); lines through e1 chi 10; lines variety 80 fixed lines; incidence 160; K/H chi 0 (rank 5 < 6). No preregistered index yields three equivalent chiral copies.
- **T4248. Peirce-copy route.** — NO_GO[NO_GO_SCOPED]: Peirce copies sigma^k W: pairwise overlaps 8, triple 0, sum 24; common g'' of the three copies dim 8 (su3 only); no three equivalent chiral contents.
- **T4249. Family verdict X16.P7.** — NO_GO[NO_GO_SCOPED]: X16.P7: every route NO_GO_SCOPED; X16.P7 NONE.
- **T4266. One-family content from the decorated star.** — CONDITIONAL CONDITIONAL_ON[fermionic MAP (Kaehler-Dirac carrier), A1 or (X22, X23b), X23a (AUTHOR_DEFINITION), A3, X10]: W under g'' = six pairwise non-isomorphic sectors (dims 2, 3, 3, 6, 1, 1: L, d^c, u^c, Q, e^c, nu^c) as functions of the selection data; realisation on a native fermionic carrier not established.
- **T4267. Hypercharge ray and normalisation.** — PROVEN_COMPUTER_ASSISTED: Hypercharge from the native centre of g'' with primitive integral character on the faithful lattice (no multiplicity normalisation): 6Y = -3, 2, -4, 1, 6, 0 on (L, d^c, u^c, Q, e^c, nu^c); A0 -3, -2, 2, 3; central kernel Z6.
- **T4268. Anomaly cancellation as a theorem.** — PROVEN_COMPUTER_ASSISTED: Anomalies vanish (SU3^3, SU3^2 U1, SU2^2 U1, U1^3, grav-U1); Witten parity even; independent traces 0. Theorem for the algebraic content.
- **T4273. B−L as an algebraic generator.** — PROVEN_COMPUTER_ASSISTED: B-L: unique element of z_so10(g'') killing A0 doublets, charges -3, -1, -1, 1, 3, 3; independent of the k u(1).

## Literature labels (correspondence only; nothing imported)

- Baez–Huerta: SU(5) ∩ (Spin(4) × Spin(6)) ↔ T4168(a). Dubois-Violette–Todorov / Krasnov: F4, Spin(9) ↔ T4168(c); octonionic-unit form blocked.
- Neher grids ↔ T4173; Loos Jordan pairs ↔ T4167; Kobayashi–Nomizu canonical connections ↔ T4196; SO(10) 16 × 16 → 10 ↔ q(x, y) (T4239); Boyle / Furey / Witten ↔ Block E (T4261).
